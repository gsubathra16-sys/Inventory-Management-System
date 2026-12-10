
package com.example.inventory;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.inventory.Product;
import com.example.inventory.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Add product
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return service.addProduct(product);
    }

    // View all products
    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    // View product by ID
    @GetMapping("/id/{id}")
    public Product getProductById(@PathVariable int id) {
        return service.getProductById(id);
    }

    // Update product
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable int id,
                                 @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        return service.deleteProduct(id);
    }
    @GetMapping("/low-stock")
    public List<Product> getLowStockProducts() {
        return service.getLowStockProducts();
    }
    @GetMapping("/search")
    public List<Product> searchProduct(@RequestParam String name) {
        return service.searchProduct(name);
    }
}
