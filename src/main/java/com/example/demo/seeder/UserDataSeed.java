package com.example.demo.seeder;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
@Order(0) // Chạy đầu tiên nhất
public class UserDataSeed implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private Faker faker;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() > 0) {
            return;
        }

        System.out.println(">>> Seeding Users...");
        for (int i = 0; i < 10; i++) {
            User user = new User();
            user.setEmail(faker.internet().emailAddress());
            user.setPassword("123456"); // Password mặc định
            user.setRole("USER");
            userRepository.save(user);
        }
        System.out.println(">>> User Seed finished");
    }
}