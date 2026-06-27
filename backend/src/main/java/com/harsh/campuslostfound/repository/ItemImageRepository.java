package com.harsh.campuslostfound.repository;

import com.harsh.campuslostfound.entity.Item;
import com.harsh.campuslostfound.entity.ItemImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemImageRepository extends JpaRepository<ItemImage, Long> {
    List<ItemImage> findByItem(Item item);
    void deleteByItem(Item item);
}
