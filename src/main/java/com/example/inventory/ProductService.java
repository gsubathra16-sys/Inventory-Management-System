
package com.example.inventory;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.example.inventory.Product;
import com.example.inventory.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Add product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // View all products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // View product by ID
    public Product getProductById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not found"));
    }

    // Update product
    public Product updateProduct(int id, Product product) {
        Product existing = getProductById(id);

        existing.setName(product.getName());
        existing.setCategory(product.getCategory());
        existing.setQuantity(product.getQuantity());
        existing.setPrice(product.getPrice());

        return repository.save(existing);
    }

    // Delete product
    public String deleteProduct(int id) {
        Product existing = getProductById(id);
        repository.delete(existing);

        return "Product deleted successfully";
    }
    public List<Product> getLowStockProducts() {
        return repository.findByQuantityLessThanEqual(5);
    }
    public List<Product> searchProduct(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }
}
