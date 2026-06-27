package com.harsh.campuslostfound.repository;

import com.harsh.campuslostfound.entity.Conversation;
import com.harsh.campuslostfound.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByConversationOrderByCreatedAtAsc(Conversation conversation);
}
