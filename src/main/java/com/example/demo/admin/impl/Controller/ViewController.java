package com.example.demo.admin.impl.Controller;

import com.example.demo.Entity.Product;
import com.example.demo.user.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ViewController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public String showProductPage(Model model) {
        List<Product> products = productService.getAllProducts();
        model.addAttribute("products", products);
        model.addAttribute("product", new Product());
        return "product_page";
    }

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product) {
        productService.createProduct(product);
        return "redirect:/products";
    }

    @PostMapping("/update")
    public String updateProduct(@RequestParam Long id, @RequestParam String name, @RequestParam double price) {
        Product existingProduct = productService.getProductById(id).orElse(null);
        if (existingProduct != null) {
            existingProduct.setName(name);
            existingProduct.setPrice(price);
            productService.updateProduct(id, existingProduct);
        }
        return "redirect:/products";
    }

    @PostMapping("/delete")
    public String deleteProduct(@RequestParam Long deletedid) {
        productService.deleteProduct(deletedid);
        return "redirect:/products";
    }
}