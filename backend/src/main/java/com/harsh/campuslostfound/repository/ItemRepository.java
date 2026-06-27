package com.harsh.campuslostfound.repository;

import com.harsh.campuslostfound.entity.Item;
import com.harsh.campuslostfound.entity.ItemStatus;
import com.harsh.campuslostfound.entity.ItemType;
import com.harsh.campuslostfound.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long>, JpaSpecificationExecutor<Item> {
    long countByOwnerAndType(User owner, ItemType type);
    long countByType(ItemType type);
    long countByStatus(ItemStatus status);
    List<Item> findTop8ByStatusOrderByCreatedAtDesc(ItemStatus status);
    List<Item> findTop5ByOwnerAndTypeOrderByCreatedAtDesc(User owner, ItemType type);

    @Query("select month(i.createdAt), count(i.id) from Item i group by month(i.createdAt) order by month(i.createdAt)")
    List<Object[]> monthlyItemCounts();

    Page<Item> findByOwner(User owner, Pageable pageable);
}
