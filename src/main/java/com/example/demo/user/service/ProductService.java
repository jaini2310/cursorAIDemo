package com.example.demo.user.service;
import com.example.demo.Entity.Product;
import com.example.demo.admin.impl.DAO.ProductDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.Optional;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductDAO productDAO;

    public List<Product> getAllProducts() {
        return productDAO.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productDAO.findById(id);
    }

    public void deleteProduct(Long id) {
        productDAO.deleteById(id);
    }

    public Product updateProduct(Long id, Product product) {
        product.setId(id);
        return productDAO.save(product);
    }

    public Product createProduct(Product product) {
        return productDAO.save(product);
    }
}