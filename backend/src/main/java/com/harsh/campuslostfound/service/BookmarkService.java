package com.harsh.campuslostfound.service;

import com.harsh.campuslostfound.entity.Bookmark;
import com.harsh.campuslostfound.entity.Item;
import com.harsh.campuslostfound.entity.User;
import com.harsh.campuslostfound.exception.ResourceNotFoundException;
import com.harsh.campuslostfound.repository.BookmarkRepository;
import com.harsh.campuslostfound.repository.ItemRepository;
import com.harsh.campuslostfound.repository.UserRepository;
import com.harsh.campuslostfound.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookmarkService {
    private final BookmarkRepository bookmarkRepository;
    private final ItemRepository itemRepository;
    private final UserRepository userRepository;

    public List<Bookmark> myBookmarks() {
        return bookmarkRepository.findByUserOrderByCreatedAtDesc(currentUser());
    }

    public void add(Long itemId) {
        User user = currentUser();
        Item item = itemRepository.findById(itemId).orElseThrow(() -> new ResourceNotFoundException("Item not found."));
        if (bookmarkRepository.findByUserAndItem(user, item).isPresent()) return;
        Bookmark bookmark = new Bookmark();
        bookmark.setUser(user);
        bookmark.setItem(item);
        bookmarkRepository.save(bookmark);
    }

    public void remove(Long itemId) {
        Item item = itemRepository.findById(itemId).orElseThrow(() -> new ResourceNotFoundException("Item not found."));
        bookmarkRepository.deleteByUserAndItem(currentUser(), item);
    }

    private User currentUser() {
        CustomUserDetails details = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findById(details.user().getId()).orElseThrow();
    }
}
