package org.example.jeeprojet;

import org.example.jeeprojet.entities.Product;
import org.example.jeeprojet.repsotory.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class
})
public class JeeprojetApplication {

    public static void main(String[] args) {
        SpringApplication.run(JeeprojetApplication.class, args);
    }

    @Bean
    public CommandLineRunner start(ProductRepository productRepository) {
        return args -> {

            productRepository.save(
                    Product.builder()
                            .name("Computer")
                            .price(5400)
                            .quantity(12)
                            .build()
            );

            productRepository.save(
                    Product.builder()
                            .name("Printer")
                            .price(1200)
                            .quantity(11)
                            .build()
            );

            productRepository.save(
                    Product.builder()
                            .name("Smart phone")
                            .price(1200)
                            .quantity(33)
                            .build()
            );

            productRepository.findAll().forEach(p -> {
                System.out.println(p.toString());
            });
        };
    }
}