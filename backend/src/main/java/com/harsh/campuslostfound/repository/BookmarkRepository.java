package com.harsh.campuslostfound.repository;

import com.harsh.campuslostfound.entity.Bookmark;
import com.harsh.campuslostfound.entity.Item;
import com.harsh.campuslostfound.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookmarkRepository extends JpaRepository<Bookmark, Long> {
    long countByUser(User user);
    List<Bookmark> findByUserOrderByCreatedAtDesc(User user);
    Optional<Bookmark> findByUserAndItem(User user, Item item);
    void deleteByUserAndItem(User user, Item item);
}
