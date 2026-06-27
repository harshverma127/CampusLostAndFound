package com.harsh.campuslostfound.repository;

import com.harsh.campuslostfound.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByNameIgnoreCase(String name);

    @Query("select c.name, count(i.id) from Category c left join Item i on i.category = c group by c.id, c.name order by count(i.id) desc")
    List<Object[]> popularCategories();
}
