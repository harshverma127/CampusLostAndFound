package com.harsh.campuslostfound.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "conversations", indexes = {
        @Index(name = "idx_conversations_item", columnList = "item_id"),
        @Index(name = "idx_conversations_users", columnList = "student_a_id,student_b_id")
})
public class Conversation extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", nullable = false)
    private Item item;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_a_id", nullable = false)
    private User studentA;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_b_id", nullable = false)
    private User studentB;
}
