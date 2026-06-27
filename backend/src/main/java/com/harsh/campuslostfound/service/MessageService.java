package com.harsh.campuslostfound.service;

import com.harsh.campuslostfound.dto.WorkflowDtos.MessageRequest;
import com.harsh.campuslostfound.dto.WorkflowDtos.MessageResponse;
import com.harsh.campuslostfound.entity.Conversation;
import com.harsh.campuslostfound.entity.Item;
import com.harsh.campuslostfound.entity.Message;
import com.harsh.campuslostfound.entity.User;
import com.harsh.campuslostfound.exception.ResourceNotFoundException;
import com.harsh.campuslostfound.repository.ConversationRepository;
import com.harsh.campuslostfound.repository.ItemRepository;
import com.harsh.campuslostfound.repository.MessageRepository;
import com.harsh.campuslostfound.repository.UserRepository;
import com.harsh.campuslostfound.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageService {
    private final ConversationRepository conversationRepository;
    private final MessageRepository messageRepository;
    private final ItemRepository itemRepository;
    private final UserRepository userRepository;

    public List<Conversation> myConversations() {
        User user = currentUser();
        return conversationRepository.findByStudentAOrStudentBOrderByUpdatedAtDesc(user, user);
    }

    public MessageResponse send(MessageRequest request) {
        User sender = currentUser();
        User recipient = userRepository.findById(request.recipientId()).orElseThrow(() -> new ResourceNotFoundException("Recipient not found."));
        Item item = itemRepository.findById(request.itemId()).orElseThrow(() -> new ResourceNotFoundException("Item not found."));
        Conversation conversation = findOrCreateConversation(item, sender, recipient);
        Message message = new Message();
        message.setConversation(conversation);
        message.setSender(sender);
        message.setBody(request.body());
        return toResponse(messageRepository.save(message));
    }

    public List<MessageResponse> messages(Long conversationId) {
        Conversation conversation = conversationRepository.findById(conversationId).orElseThrow(() -> new ResourceNotFoundException("Conversation not found."));
        User user = currentUser();
        if (!conversation.getStudentA().getId().equals(user.getId()) && !conversation.getStudentB().getId().equals(user.getId())) {
            throw new AccessDeniedException("You are not part of this conversation.");
        }
        return messageRepository.findByConversationOrderByCreatedAtAsc(conversation).stream().map(this::toResponse).toList();
    }

    private Conversation findOrCreateConversation(Item item, User sender, User recipient) {
        List<User> users = List.of(sender, recipient).stream().sorted(Comparator.comparing(User::getId)).toList();
        return conversationRepository.findByItemIdAndStudentAAndStudentB(item.getId(), users.get(0), users.get(1)).orElseGet(() -> {
            Conversation conversation = new Conversation();
            conversation.setItem(item);
            conversation.setStudentA(users.get(0));
            conversation.setStudentB(users.get(1));
            return conversationRepository.save(conversation);
        });
    }

    private User currentUser() {
        CustomUserDetails details = (CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return userRepository.findById(details.user().getId()).orElseThrow();
    }

    private MessageResponse toResponse(Message message) {
        return new MessageResponse(message.getId(), message.getConversation().getId(), message.getSender().getName(), message.getBody(), message.isReadByRecipient(), message.getCreatedAt());
    }
}
