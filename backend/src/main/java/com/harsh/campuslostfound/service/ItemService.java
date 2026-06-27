package com.harsh.campuslostfound.service;

import com.harsh.campuslostfound.dto.ItemDtos.ItemRequest;
import com.harsh.campuslostfound.dto.ItemDtos.ItemResponse;
import com.harsh.campuslostfound.dto.ItemDtos.MatchResponse;
import com.harsh.campuslostfound.entity.Category;
import com.harsh.campuslostfound.entity.Item;
import com.harsh.campuslostfound.entity.ItemImage;
import com.harsh.campuslostfound.entity.ItemStatus;
import com.harsh.campuslostfound.entity.ItemType;
import com.harsh.campuslostfound.entity.User;
import com.harsh.campuslostfound.exception.BadRequestException;
import com.harsh.campuslostfound.exception.ResourceNotFoundException;
import com.harsh.campuslostfound.repository.CategoryRepository;
import com.harsh.campuslostfound.repository.ItemImageRepository;
import com.harsh.campuslostfound.repository.ItemRepository;
import com.harsh.campuslostfound.repository.UserRepository;
import com.harsh.campuslostfound.security.CustomUserDetails;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {
    private final ItemRepository itemRepository;
    private final CategoryRepository categoryRepository;
    private final ItemImageRepository imageRepository;
    private final UserRepository userRepository;
    private final ActivityService activityService;

    public Page<ItemResponse> search(String keyword, ItemType type, Long categoryId, String brand, String color, ItemStatus status, String location, Pageable pageable) {
        return itemRepository.findAll((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (keyword != null && !keyword.isBlank()) {
                String like = "%" + keyword.toLowerCase() + "%";
                predicates.add(cb.or(cb.like(cb.lower(root.get("title")), like), cb.like(cb.lower(root.get("description")), like)));
            }
            if (type != null) predicates.add(cb.equal(root.get("type"), type));
            if (categoryId != null) predicates.add(cb.equal(root.get("category").get("id"), categoryId));
            if (brand != null && !brand.isBlank()) predicates.add(cb.like(cb.lower(root.get("brand")), "%" + brand.toLowerCase() + "%"));
            if (color != null && !color.isBlank()) predicates.add(cb.like(cb.lower(root.get("color")), "%" + color.toLowerCase() + "%"));
            if (status != null) predicates.add(cb.equal(root.get("status"), status));
            if (location != null && !location.isBlank()) predicates.add(cb.like(cb.lower(root.get("location")), "%" + location.toLowerCase() + "%"));
            return cb.and(predicates.toArray(Predicate[]::new));
        }, pageable).map(this::toResponse);
    }

    @Transactional
    public ItemResponse create(ItemRequest request) {
        Item item = fillItem(new Item(), request);
        item.setOwner(currentUser());
        Item saved = itemRepository.save(item);
        saveImages(saved, request.imageUrls());
        activityService.log(saved.getOwner(), "ITEM_CREATED", saved.getTitle());
        return toResponse(itemRepository.findById(saved.getId()).orElseThrow());
    }

    @Transactional
    public ItemResponse update(Long id, ItemRequest request) {
        Item item = itemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Item not found."));
        checkOwner(item);
        imageRepository.deleteByItem(item);
        fillItem(item, request);
        saveImages(item, request.imageUrls());
        activityService.log(item.getOwner(), "ITEM_UPDATED", item.getTitle());
        return toResponse(itemRepository.save(item));
    }

    public void delete(Long id) {
        Item item = itemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Item not found."));
        checkOwner(item);
        itemRepository.delete(item);
    }

    public List<MatchResponse> matches(Long itemId) {
        Item item = itemRepository.findById(itemId).orElseThrow(() -> new ResourceNotFoundException("Item not found."));
        ItemType oppositeType = item.getType() == ItemType.LOST ? ItemType.FOUND : ItemType.LOST;
        return itemRepository.findTop8ByStatusOrderByCreatedAtDesc(ItemStatus.OPEN).stream()
                .filter(other -> other.getType() == oppositeType)
                .map(other -> new MatchResponse(other.getId(), other.getTitle(), other.getCategory().getName(), other.getBrand(), other.getColor(), other.getLocation(), score(item, other), "Possible Match (" + score(item, other) + "%)"))
                .filter(match -> match.score() >= 40)
                .toList();
    }

    public ItemResponse get(Long id) {
        return itemRepository.findById(id).map(this::toResponse).orElseThrow(() -> new ResourceNotFoundException("Item not found."));
    }

    private Item fillItem(Item item, ItemRequest request) {
        Category category = categoryRepository.findById(request.categoryId()).orElseThrow(() -> new ResourceNotFoundException("Category not found."));
        item.setTitle(request.title());
        item.setDescription(request.description());
        item.setType(request.type());
        item.setCategory(category);
        item.setBrand(request.brand());
        item.setColor(request.color());
        item.setLocation(request.location());
        item.setIncidentDate(request.incidentDate());
        item.setReward(request.reward());
        return item;
    }

    private void saveImages(Item item, List<String> imageUrls) {
        if (imageUrls == null) return;
        for (int i = 0; i < imageUrls.size(); i++) {
            ItemImage image = new ItemImage();
            image.setItem(item);
            image.setImageUrl(imageUrls.get(i));
            image.setPrimaryImage(i == 0);
            imageRepository.save(image);
        }
    }

    private int score(Item a, Item b) {
        int score = 0;
        if (a.getCategory().getId().equals(b.getCategory().getId())) score += 40;
        if (same(a.getBrand(), b.getBrand())) score += 30;
        if (same(a.getColor(), b.getColor())) score += 20;
        if (keywordsMatch(a, b)) score += 10;
        return score;
    }

    private boolean keywordsMatch(Item a, Item b) {
        String text = (b.getTitle() + " " + b.getDescription()).toLowerCase();
        for (String word : a.getTitle().toLowerCase().split("\\s+")) {
            if (word.length() > 3 && text.contains(word)) return true;
        }
        return false;
    }

    private boolean same(String a, String b) {
        return a != null && b != null && a.equalsIgnoreCase(b);
    }

    private void checkOwner(Item item) {
        User user = currentUser();
        if (!item.getOwner().getId().equals(user.getId()) && user.getRole().name().equals("STUDENT")) {
            throw new AccessDeniedException("Only the owner can change this item.");
        }
    }

    private User currentUser() {
        CustomUserDetails details = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findById(details.user().getId()).orElseThrow(() -> new BadRequestException("User not found."));
    }

    private ItemResponse toResponse(Item item) {
        return new ItemResponse(item.getId(), item.getTitle(), item.getDescription(), item.getType(), item.getStatus(), item.getCategory().getId(), item.getCategory().getName(), item.getBrand(), item.getColor(), item.getLocation(), item.getIncidentDate(), item.getReward(), item.getOwner().getName(), item.getOwner().getId(), imageRepository.findByItem(item).stream().map(ItemImage::getImageUrl).toList(), item.getCreatedAt());
    }
}
