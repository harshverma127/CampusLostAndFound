package com.harsh.campuslostfound.controller;

import com.harsh.campuslostfound.dto.WorkflowDtos.MessageRequest;
import com.harsh.campuslostfound.dto.WorkflowDtos.MessageResponse;
import com.harsh.campuslostfound.entity.Bookmark;
import com.harsh.campuslostfound.entity.Conversation;
import com.harsh.campuslostfound.service.BookmarkService;
import com.harsh.campuslostfound.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class WorkflowController {
    private final BookmarkService bookmarkService;
    private final MessageService messageService;

    @GetMapping("/bookmarks")
    public List<Bookmark> bookmarks() {
        return bookmarkService.myBookmarks();
    }

    @PostMapping("/bookmarks/{itemId}")
    public void bookmark(@PathVariable Long itemId) {
        bookmarkService.add(itemId);
    }

    @DeleteMapping("/bookmarks/{itemId}")
    public void removeBookmark(@PathVariable Long itemId) {
        bookmarkService.remove(itemId);
    }

    @GetMapping("/conversations")
    public List<Conversation> conversations() {
        return messageService.myConversations();
    }

    @PostMapping("/messages")
    public MessageResponse send(@Valid @RequestBody MessageRequest request) {
        return messageService.send(request);
    }

    @GetMapping("/conversations/{id}/messages")
    public List<MessageResponse> messages(@PathVariable Long id) {
        return messageService.messages(id);
    }
}
