package com.example.demo.seeder;

import com.example.demo.entity.Category;
import com.example.demo.service.CategoryService;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
@Order(1) // Chạy đầu tiên sau User
public class CategoryDataSeed implements CommandLineRunner {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private Faker faker;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(">>> Checking Category seed...");
        
        if (categoryService.getAllCategories().size() > 0) {
            System.out.println(">>> Categories already exist, skip seeding.");
            return;
        }
        
        System.out.println(">>> Seeding Categories...");
        for (int i = 0; i < 10; i++) {
            Category category = new Category();
            category.setName(faker.commerce().department());
            category.setThumbnail("thumbnail_" + i + ".jpg");
            categoryService.saveCategory(category);
        }
        System.out.println(">>> Category seed finished");
    }
}
