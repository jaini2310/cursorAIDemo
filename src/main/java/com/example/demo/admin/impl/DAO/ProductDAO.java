package com.example.demo.admin.impl.DAO;
import com.example.demo.Entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductDAO {
    Optional<Product> findById(Long id);
    Product save(Product existingProduct);
    void deleteById(Long id);
    List<Product> findAll();
}