package com.harsh.campuslostfound.repository;

import com.harsh.campuslostfound.entity.Conversation;
import com.harsh.campuslostfound.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {
    List<Conversation> findByStudentAOrStudentBOrderByUpdatedAtDesc(User studentA, User studentB);
    Optional<Conversation> findByItemIdAndStudentAAndStudentB(Long itemId, User studentA, User studentB);
}
