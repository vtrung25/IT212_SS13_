package com.technova.shop;

import com.technova.shop.entity.Product;
import com.technova.shop.entity.Role;
import com.technova.shop.entity.User;
import com.technova.shop.repository.ProductRepository;
import com.technova.shop.repository.RoleRepository;
import com.technova.shop.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.util.List;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShopApplication.class, args);
    }

    @Bean
    public CommandLineRunner databaseSeeder(RoleRepository roleRepository,
                                            UserRepository userRepository,
                                            ProductRepository productRepository,
                                            PasswordEncoder passwordEncoder) {
        return args -> {
            // 1. Seed Roles
            Role customerRole = roleRepository.findByRoleName("ROLE_CUSTOMER")
                    .orElseGet(() -> roleRepository.save(
                            Role.builder().roleName("ROLE_CUSTOMER").description("Default Shopper").build()));

            Role staffRole = roleRepository.findByRoleName("ROLE_STAFF")
                    .orElseGet(() -> roleRepository.save(
                            Role.builder().roleName("ROLE_STAFF").description("Warehouse Staff").build()));

            Role managerRole = roleRepository.findByRoleName("ROLE_MANAGER")
                    .orElseGet(() -> roleRepository.save(
                            Role.builder().roleName("ROLE_MANAGER").description("Store Manager").build()));

            // 2. Seed Users
            if (!userRepository.existsByUsername("admin_manager")) {
                userRepository.save(User.builder()
                        .username("admin_manager")
                        .password(passwordEncoder.encode("password123"))
                        .email("manager@technova.com")
                        .fullName("Manager TechNova")
                        .phone("0987654321")
                        .role(managerRole)
                        .build());
            }

            if (!userRepository.existsByUsername("warehouse_staff")) {
                userRepository.save(User.builder()
                        .username("warehouse_staff")
                        .password(passwordEncoder.encode("password123"))
                        .email("staff@technova.com")
                        .fullName("Staff TechNova")
                        .phone("0912345678")
                        .role(staffRole)
                        .build());
            }

            if (!userRepository.existsByUsername("test_customer")) {
                userRepository.save(User.builder()
                        .username("test_customer")
                        .password(passwordEncoder.encode("password123"))
                        .email("customer@gmail.com")
                        .fullName("Customer TechNova")
                        .phone("0900000001")
                        .role(customerRole)
                        .build());
            }

            // 3. Seed Products
            if (productRepository.count() == 0) {
                productRepository.saveAll(List.of(
                        Product.builder()
                                .name("iPhone 15 Pro Max")
                                .category("PHONE")
                                .price(new BigDecimal("1200.00"))
                                .stock(50)
                                .description("Apple flagship smartphone with titanium design.")
                                .build(),
                        Product.builder()
                                .name("Samsung Galaxy S24 Ultra")
                                .category("PHONE")
                                .price(new BigDecimal("1100.00"))
                                .stock(40)
                                .description("Samsung smartphone with Galaxy AI capabilities.")
                                .build(),
                        Product.builder()
                                .name("MacBook Pro M3 Max")
                                .category("LAPTOP")
                                .price(new BigDecimal("2499.00"))
                                .stock(15)
                                .description("Professional Apple laptop powered by M3 Max chip.")
                                .build(),
                        Product.builder()
                                .name("Dell XPS 15")
                                .category("LAPTOP")
                                .price(new BigDecimal("1850.00"))
                                .stock(20)
                                .description("High performance Windows laptop from Dell.")
                                .build()
                ));
            }
        };
    }
}
