package com.example.bai4_ss4.controller;


import com.example.bai4_ss4.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product("P001", "Laptop", 1500, 10));
        products.add(new Product("P002", "Phone", 800, 20));
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(@PathVariable String productId, @RequestBody Product product) {
        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                p.setName(product.getName());
                p.setPrice(product.getPrice());
                p.setStock(product.getStock());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.status(404).body("Không tìm thấy sản phẩm");
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable String productId) {

        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                products.remove(p);
                return ResponseEntity.ok("xóa thành công");
            }
        }

        return ResponseEntity
                .status(404)
                .body("không tìm thấy sản phẩm");
    }
}
