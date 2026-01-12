package com.example.demo.seeder;

import com.example.demo.entity.Order; // Đây là Entity của bạn
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.OrderService;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Profile("dev")
@org.springframework.core.annotation.Order(2) // chạy sau UserSeeder
public class OrderSeeder implements CommandLineRunner {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private Faker faker;

    @Override
    public void run(String... args) {
        System.out.println(">>> Checking Order seed...");

        if (orderService.countOrders() > 0) {
            System.out.println(">>> Orders already exist, skip seeding.");
            return;
        }

        List<User> users = userRepository.findAll();
        if (users.isEmpty()) {
            System.out.println(">>> No users found. Seed User first!");
            return;
        }

        System.out.println(">>> Seeding Orders...");

        for (int i = 0; i < 20; i++) {
            Order order = new Order();
            order.setCode("ORD-" + faker.number().digits(6));
            order.setStatus("PENDING");
            order.setCreatedAt(LocalDateTime.now());

            // LẤY USER ĐÃ CÓ ID (QUAN TRỌNG)
            User user = users.get(faker.random().nextInt(users.size()));
            order.setUser(user);

            orderService.saveOrder(order);
        }

        System.out.println(">>> Order seeding completed!");
    }
}
