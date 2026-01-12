package com.example.demo.seeder;

import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.service.ProductService;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
@Profile("dev")
@org.springframework.core.annotation.Order(3) // Chạy sau Category và Order
public class ProductSeeder implements CommandLineRunner {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private Faker faker;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(">>> Checking Product seed...");

        // Kiểm tra nếu đã có product thì bỏ qua
        List<Product> existingProducts = productService.getAllProducts();
        if (!existingProducts.isEmpty()) {
            System.out.println(">>> Products already exist, skip seeding.");
            return;
        }

        // Lấy tất cả categories
        List<Category> categories = categoryRepository.findAll();
        if (categories.isEmpty()) {
            System.out.println(">>> No categories found. Seed Category first!");
            return;
        }

        System.out.println(">>> Seeding Products...");

        for (int i = 0; i < 50; i++) {
            Product product = new Product();
            product.setName(faker.commerce().productName());
            product.setDescription(faker.lorem().paragraph());
            
            // Giá từ 10,000 đến 1,000,000
            BigDecimal price = BigDecimal.valueOf(faker.number().numberBetween(10000, 1000000));
            product.setPrice(price);
            
            // Số lượng từ 0 đến 100
            product.setQuantity(faker.number().numberBetween(0, 100));
            
            // Lượt xem từ 0 đến 1000
            product.setView(faker.number().numberBetween(0, 1000));
            
            // Gán category ngẫu nhiên
            Category category = categories.get(faker.random().nextInt(categories.size()));
            product.setCategory(category);
            
            product.setCreatedAt(LocalDateTime.now());
            
            productService.saveProduct(product);
        }

        System.out.println(">>> Product seeding completed!");
    }
}
