
package com.example.inventory;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    List<Product> findByQuantityLessThanEqual(int quantity);
    List<Product> findByNameContainingIgnoreCase(String name);

}