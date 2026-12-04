
package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.ProductEntity;
import com.example.demo.Service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Hello message
    @GetMapping("/hello")
    public String name() {
        return "Product Management System";
    }

    // Add product
    @PostMapping
    public ProductEntity addProduct(@RequestBody ProductEntity product) {
        return service.addProduct(product);
    }

    // Get all products
    @GetMapping
    public List<ProductEntity> getAllProducts() {
        return service.getAllProducts();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ProductEntity getProductById(@PathVariable int id) {
        return service.getProductById(id);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }

    // Update product
    @PutMapping("/{id}")
    public ProductEntity updateProduct(
            @PathVariable int id,
            @RequestBody ProductEntity product) {

        return service.updateProduct(id, product);
    }

    // Get products by category
    @GetMapping("/category/{category}")
    public List<ProductEntity> getProductByCategory(
            @PathVariable String category) {

        return service.getProductByCategory(category);
    }
}
