package com.harsh.campuslostfound.repository;

import com.harsh.campuslostfound.entity.ActivityLog;
import com.harsh.campuslostfound.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {
    List<ActivityLog> findTop20ByUserOrderByCreatedAtDesc(User user);
    List<ActivityLog> findTop100ByOrderByCreatedAtDesc();
}
