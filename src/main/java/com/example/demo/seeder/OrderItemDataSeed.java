package com.example.demo.seeder;

import com.example.demo.entity.Order;
import com.example.demo.entity.OrderItem;
import com.example.demo.entity.Product;
import com.example.demo.repository.OrderItemRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductRepository;
import net.datafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@Profile("dev")
@org.springframework.core.annotation.Order(4) // Chạy cuối cùng
public class OrderItemDataSeed implements CommandLineRunner {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private Faker faker;

    @Override
    public void run(String... args) throws Exception {
        System.out.println(">>> Checking OrderItem seed...");

        // Kiểm tra nếu đã có order items thì bỏ qua
        if (orderItemRepository.count() > 0) {
            System.out.println(">>> OrderItems already exist, skip seeding.");
            return;
        }

        // Lấy tất cả orders và products
        List<Order> orders = orderRepository.findAll();
        List<Product> products = productRepository.findAll();

        if (orders.isEmpty()) {
            System.out.println(">>> No orders found. Seed Order first!");
            return;
        }

        if (products.isEmpty()) {
            System.out.println(">>> No products found. Seed Product first!");
            return;
        }

        System.out.println(">>> Seeding OrderItems...");

        // Mỗi order sẽ có từ 1-5 order items
        for (Order order : orders) {
            int numberOfItems = faker.number().numberBetween(1, 6);
            
            for (int i = 0; i < numberOfItems; i++) {
                OrderItem orderItem = new OrderItem();
                
                // Chọn product ngẫu nhiên
                Product product = products.get(faker.random().nextInt(products.size()));
                orderItem.setProduct(product);
                orderItem.setOrder(order);
                
                // Số lượng từ 1 đến 5
                orderItem.setQuantity(faker.number().numberBetween(1, 6));
                
                // Giá là giá của product
                orderItem.setPrice(product.getPrice());
                
                orderItemRepository.save(orderItem);
            }
        }

        System.out.println(">>> OrderItem seeding completed!");
    }
}
