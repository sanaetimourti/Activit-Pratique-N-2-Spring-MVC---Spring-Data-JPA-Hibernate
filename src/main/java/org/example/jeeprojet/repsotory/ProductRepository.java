package org.example.jeeprojet.repsotory;
import org.example.jeeprojet.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.nio.file.FileStore;

public interface ProductRepository extends jpaRepository<Product, Long> {
    FileStore save(Product.ProductBuilder builder);

    Iterable<Object> findAll();

    void save(Product computer);
}
