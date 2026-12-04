
package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.ProductEntity;
import com.example.demo.Repository.ProductRepository;

@Component
public class ProductDAO {

    private final ProductRepository repository;

    public ProductDAO(ProductRepository repository) {
        this.repository = repository;
    }

    // Add product
    public ProductEntity saveProduct(ProductEntity product) {
        return repository.save(product);
    }

    // Get all products
    public List<ProductEntity> getAllProducts() {
        return repository.findAll();
    }

    // Get product by ID
    public ProductEntity getProductById(int id) {
        return repository.findById(id).orElseThrow();
    }

    // Delete product
    public void deleteProduct(int id) {
        repository.deleteById(id);
    }

    // Update product
    public ProductEntity updateProduct(int id, ProductEntity product) {

        ProductEntity oldData =
                repository.findById(id).orElseThrow();

        oldData.setProductName(product.getProductName());
        oldData.setCategory(product.getCategory());
        oldData.setBrand(product.getBrand());
        oldData.setPrice(product.getPrice());
        oldData.setQuantity(product.getQuantity());
        oldData.setSupplierName(product.getSupplierName());
        oldData.setAvailability(product.isAvailability());

        return repository.save(oldData);
    }

    // Get products by category
    public List<ProductEntity> getProductByCategory(String category) {
        return repository.findByCategory(category);
    }
}
