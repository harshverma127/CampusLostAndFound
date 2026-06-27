package com.harsh.campuslostfound.config;

import com.harsh.campuslostfound.entity.Category;
import com.harsh.campuslostfound.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final CategoryRepository categoryRepository;

    @Override
    public void run(String... args) {
        List.of("Electronics", "Books", "ID Cards", "Bags", "Keys", "Clothing", "Sports", "Stationery")
                .forEach(name -> categoryRepository.findByNameIgnoreCase(name).orElseGet(() -> {
                    Category category = new Category();
                    category.setName(name);
                    category.setDescription("Campus lost and found category for " + name.toLowerCase() + ".");
                    return categoryRepository.save(category);
                }));
    }
}
