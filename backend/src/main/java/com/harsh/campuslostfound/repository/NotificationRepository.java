package com.harsh.campuslostfound.repository;

import com.harsh.campuslostfound.entity.Notification;
import com.harsh.campuslostfound.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserOrderByCreatedAtDesc(User user);
}
