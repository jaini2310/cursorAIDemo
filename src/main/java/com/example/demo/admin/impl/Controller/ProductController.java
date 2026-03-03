package com.example.demo.admin.impl.Controller;

import com.example.demo.Entity.Product;
import com.example.demo.user.service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping("/")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        // #region agent log
        try {
            FileWriter fw = new FileWriter("c:\\Users\\197405\\Downloads\\demo\\demo\\.cursor\\debug.log", true);
            fw.write("{\"id\":\"log_" + System.currentTimeMillis() + "_" + Thread.currentThread().getId()
                    + "\",\"timestamp\":" + Instant.now().toEpochMilli()
                    + ",\"location\":\"ProductController.java:createProduct\",\"message\":\"createProduct called\""
                    + ",\"data\":{\"name\":\"" + (product.getName() != null ? product.getName().replace("\"", "\\\"") : "null")
                    + "\",\"price\":" + product.getPrice()
                    + "},\"runId\":\"run1\",\"hypothesisId\":\"D\"}\n");
            fw.close();
        } catch (IOException e) {
            // swallow logging errors
        }
        // #endregion

        Product createdProduct = productService.createProduct(product);
        return ResponseEntity.ok(createdProduct);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id).orElse(null);

        // #region agent log
        try {
            FileWriter fw = new FileWriter("c:\\Users\\197405\\Downloads\\demo\\demo\\.cursor\\debug.log", true);
            fw.write("{\"id\":\"log_" + System.currentTimeMillis() + "_" + Thread.currentThread().getId()
                    + "\",\"timestamp\":" + Instant.now().toEpochMilli()
                    + ",\"location\":\"ProductController.java:getProductById\",\"message\":\"getProductById result\""
                    + ",\"data\":{\"id\":" + id + ",\"found\":" + (product != null) + "},\"runId\":\"run1\",\"hypothesisId\":\"B\"}\n");
            fw.close();
        } catch (IOException e) {
            // swallow logging errors
        }
        // #endregion

        return product != null ? ResponseEntity.ok(product) : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();

        // #region agent log
        try {
            FileWriter fw = new FileWriter("c:\\Users\\197405\\Downloads\\demo\\demo\\.cursor\\debug.log", true);
            fw.write("{\"id\":\"log_" + System.currentTimeMillis() + "_" + Thread.currentThread().getId()
                    + "\",\"timestamp\":" + Instant.now().toEpochMilli()
                    + ",\"location\":\"ProductController.java:getAllProducts\",\"message\":\"getAllProducts result\""
                    + ",\"data\":{\"count\":" + (products != null ? products.size() : 0)
                    + "},\"runId\":\"run1\",\"hypothesisId\":\"C\"}\n");
            fw.close();
        } catch (IOException e) {
            // swallow logging errors
        }
        // #endregion

        return ResponseEntity.ok(products);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        try {
            Product updatedProduct = productService.updateProduct(id, product);
            return ResponseEntity.ok(updatedProduct);
        } catch (EntityNotFoundException e) {
            // #region agent log
            try {
                FileWriter fw = new FileWriter("c:\\Users\\197405\\Downloads\\demo\\demo\\.cursor\\debug.log", true);
                fw.write("{\"id\":\"log_" + System.currentTimeMillis() + "_" + Thread.currentThread().getId()
                        + "\",\"timestamp\":" + Instant.now().toEpochMilli()
                        + ",\"location\":\"ProductController.java:updateProduct\",\"message\":\"updateProduct EntityNotFound\""
                        + ",\"data\":{\"id\":" + id + "},\"runId\":\"run1\",\"hypothesisId\":\"E\"}\n");
                fw.close();
            } catch (IOException ioException) {
                // swallow logging errors
            }
            // #endregion
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        // #region agent log
        try {
            FileWriter fw = new FileWriter("c:\\Users\\197405\\Downloads\\demo\\demo\\.cursor\\debug.log", true);
            fw.write("{\"id\":\"log_" + System.currentTimeMillis() + "_" + Thread.currentThread().getId()
                    + "\",\"timestamp\":" + Instant.now().toEpochMilli()
                    + ",\"location\":\"ProductController.java:deleteProduct\",\"message\":\"deleteProduct called\""
                    + ",\"data\":{\"id\":" + id + "},\"runId\":\"run1\",\"hypothesisId\":\"F\"}\n");
            fw.close();
        } catch (IOException e) {
            // swallow logging errors
        }
        // #endregion

        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully");
    }
}
