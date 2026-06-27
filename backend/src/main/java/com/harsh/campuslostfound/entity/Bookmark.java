package com.harsh.campuslostfound.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "bookmarks", uniqueConstraints = @UniqueConstraint(name = "uk_bookmark_user_item", columnNames = {"user_id", "item_id"}), indexes = {
        @Index(name = "idx_bookmarks_user", columnList = "user_id"),
        @Index(name = "idx_bookmarks_item", columnList = "item_id")
})
public class Bookmark extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    private Item item;
}
