package com.harsh.campuslostfound.controller;

import com.harsh.campuslostfound.dto.ItemDtos.ItemRequest;
import com.harsh.campuslostfound.dto.ItemDtos.ItemResponse;
import com.harsh.campuslostfound.dto.ItemDtos.MatchResponse;
import com.harsh.campuslostfound.entity.ItemStatus;
import com.harsh.campuslostfound.entity.ItemType;
import com.harsh.campuslostfound.service.ItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {
    private final ItemService itemService;

    @GetMapping
    public Page<ItemResponse> search(@RequestParam(required = false) String keyword,
                                     @RequestParam(required = false) ItemType type,
                                     @RequestParam(required = false) Long categoryId,
                                     @RequestParam(required = false) String brand,
                                     @RequestParam(required = false) String color,
                                     @RequestParam(required = false) ItemStatus status,
                                     @RequestParam(required = false) String location,
                                     Pageable pageable) {
        return itemService.search(keyword, type, categoryId, brand, color, status, location, pageable);
    }

    @GetMapping("/{id}")
    public ItemResponse get(@PathVariable Long id) {
        return itemService.get(id);
    }

    @PostMapping
    public ItemResponse create(@Valid @RequestBody ItemRequest request) {
        return itemService.create(request);
    }

    @PutMapping("/{id}")
    public ItemResponse update(@PathVariable Long id, @Valid @RequestBody ItemRequest request) {
        return itemService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        itemService.delete(id);
    }

    @GetMapping("/{id}/matches")
    public List<MatchResponse> matches(@PathVariable Long id) {
        return itemService.matches(id);
    }
}
