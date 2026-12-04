
package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.ProductDAO;
import com.example.demo.Model.ProductEntity;

@Service
public class ProductService {

    private final ProductDAO dao;

    public ProductService(ProductDAO dao) {
        this.dao = dao;
    }

    // Add product
    public ProductEntity addProduct(ProductEntity product) {
        return dao.saveProduct(product);
    }

    // Get all products
    public List<ProductEntity> getAllProducts() {
        return dao.getAllProducts();
    }

    // Get product by ID
    public ProductEntity getProductById(int id) {
        return dao.getProductById(id);
    }

    // Delete product
    public void deleteProduct(int id) {
        dao.deleteProduct(id);
    }

    // Update product
    public ProductEntity updateProduct(int id, ProductEntity product) {
        return dao.updateProduct(id, product);
    }

    // Get products by category
    public List<ProductEntity> getProductByCategory(String category) {
        return dao.getProductByCategory(category);
    }
}
