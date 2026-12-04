
package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Model.ProductEntity;

public interface ProductRepository
        extends JpaRepository<ProductEntity, Integer> {

    List<ProductEntity> findByCategory(String category);
}
