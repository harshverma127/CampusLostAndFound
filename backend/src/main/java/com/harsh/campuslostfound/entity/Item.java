package com.harsh.campuslostfound.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "items", indexes = {
        @Index(name = "idx_items_type_status", columnList = "type,status"),
        @Index(name = "idx_items_brand", columnList = "brand"),
        @Index(name = "idx_items_color", columnList = "color"),
        @Index(name = "idx_items_location", columnList = "location"),
        @Index(name = "idx_items_category", columnList = "category_id")
})
public class Item extends BaseEntity {
    @Column(nullable = false, length = 140)
    private String title;

    @Column(nullable = false, length = 1200)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ItemType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ItemStatus status = ItemStatus.OPEN;

    @Column(length = 80)
    private String brand;

    @Column(length = 60)
    private String color;

    @Column(nullable = false, length = 140)
    private String location;

    @Column(nullable = false)
    private LocalDate incidentDate;

    @Column(precision = 10, scale = 2)
    private BigDecimal reward;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @OneToMany(mappedBy = "item", orphanRemoval = true)
    @JsonIgnore
    private List<ItemImage> images = new ArrayList<>();
}
