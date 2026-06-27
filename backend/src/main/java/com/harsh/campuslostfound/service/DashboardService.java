package com.harsh.campuslostfound.service;

import com.harsh.campuslostfound.dto.DashboardDtos.AdminDashboard;
import com.harsh.campuslostfound.dto.DashboardDtos.StudentDashboard;
import com.harsh.campuslostfound.dto.ItemDtos.ItemResponse;
import com.harsh.campuslostfound.dto.WorkflowDtos.ClaimResponse;
import com.harsh.campuslostfound.entity.Claim;
import com.harsh.campuslostfound.entity.ClaimStatus;
import com.harsh.campuslostfound.entity.Item;
import com.harsh.campuslostfound.entity.ItemImage;
import com.harsh.campuslostfound.entity.ItemStatus;
import com.harsh.campuslostfound.entity.ItemType;
import com.harsh.campuslostfound.entity.User;
import com.harsh.campuslostfound.repository.CategoryRepository;
import com.harsh.campuslostfound.repository.ClaimRepository;
import com.harsh.campuslostfound.repository.ItemImageRepository;
import com.harsh.campuslostfound.repository.ItemRepository;
import com.harsh.campuslostfound.repository.UserRepository;
import com.harsh.campuslostfound.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardService {
    private final UserRepository userRepository;
    private final ItemRepository itemRepository;
    private final ClaimRepository claimRepository;
    private final ItemImageRepository itemImageRepository;
    private final CategoryRepository categoryRepository;

    public StudentDashboard studentDashboard() {
        User user = currentUser();
        return new StudentDashboard(
                itemRepository.countByOwnerAndType(user, ItemType.LOST),
                itemRepository.countByOwnerAndType(user, ItemType.FOUND),
                claimRepository.countByClaimant(user),
                claimRepository.countByClaimantAndStatus(user, ClaimStatus.APPROVED),
                itemRepository.findTop5ByOwnerAndTypeOrderByCreatedAtDesc(user, ItemType.LOST).stream().map(this::toItemResponse).toList(),
                itemRepository.findTop5ByOwnerAndTypeOrderByCreatedAtDesc(user, ItemType.FOUND).stream().map(this::toItemResponse).toList(),
                claimRepository.findByClaimantOrderByCreatedAtDesc(user).stream().limit(5).map(this::toClaimResponse).toList()
        );
    }

    public AdminDashboard adminDashboard() {
        return new AdminDashboard(
                userRepository.count(),
                itemRepository.count(),
                itemRepository.countByType(ItemType.LOST),
                itemRepository.countByType(ItemType.FOUND),
                claimRepository.count(),
                itemRepository.countByStatus(ItemStatus.RETURNED),
                itemRepository.countByStatus(ItemStatus.RETURNED),
                claimRepository.countByStatus(ClaimStatus.PENDING),
                rowsToMap(categoryRepository.popularCategories()),
                rowsToMap(userRepository.mostActiveUsers(PageRequest.of(0, 5))),
                rowsToMap(itemRepository.monthlyItemCounts())
        );
    }

    private Map<String, Long> rowsToMap(Iterable<Object[]> rows) {
        Map<String, Long> map = new LinkedHashMap<>();
        for (Object[] row : rows) {
            map.put(String.valueOf(row[0]), (Long) row[1]);
        }
        return map;
    }

    private User currentUser() {
        CustomUserDetails details = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findById(details.user().getId()).orElseThrow();
    }

    private ItemResponse toItemResponse(Item item) {
        List<String> imageUrls = itemImageRepository.findByItem(item).stream().map(ItemImage::getImageUrl).toList();
        return new ItemResponse(item.getId(), item.getTitle(), item.getDescription(), item.getType(), item.getStatus(), item.getCategory().getId(), item.getCategory().getName(), item.getBrand(), item.getColor(), item.getLocation(), item.getIncidentDate(), item.getReward(), item.getOwner().getName(), item.getOwner().getId(), imageUrls, item.getCreatedAt());
    }

    private ClaimResponse toClaimResponse(Claim claim) {
        return new ClaimResponse(claim.getId(), claim.getItem().getId(), claim.getItem().getTitle(), claim.getClaimant().getName(), claim.getItem().getOwner().getName(), claim.getProofDescription(), claim.getStatus(), claim.getCreatedAt());
    }
}
