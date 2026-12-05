package com.tasara.tasarabeauty.controller;

import com.tasara.tasarabeauty.entity.Product;
import com.tasara.tasarabeauty.exception.ResponseException;
import com.tasara.tasarabeauty.repository.AdminRepository;
import com.tasara.tasarabeauty.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("/tasara/admin")
public class AdminController {

    @Autowired
    ProductService productService;

    private static AdminRepository adminRepository;

    @GetMapping("/ls")
    public  ResponseEntity<?> getAllAdmins(){
        try{
            return ResponseEntity.status(OK).body(adminRepository.findAll());
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }


    @GetMapping("/products")
    public ResponseEntity<?> getAllProducts() {
        try {
            return ResponseEntity.status(OK).body(productService.getProductsAdminDTO());
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }


    @PostMapping("/products")
    public ResponseEntity<?> createProduct(@RequestBody Product product) {
        Product savedProduct = productService.addProduct(product);
        try {
            return ResponseEntity.status(CREATED).body(savedProduct);
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }

    @PatchMapping("/products/{productId}/featured")
    public ResponseEntity<?> toggleFeatured(@PathVariable String productId) {
          try{
              return ResponseEntity.ok(productService.toggleFeatured(productId));
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }

    @PatchMapping("/products/{productId}/stock")
    public ResponseEntity<?> toggleStock(@PathVariable String productId) {
        try{
            return ResponseEntity.ok(productService.toggleStock(productId));
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }

    @PatchMapping("/products/{productId}/active")
    public ResponseEntity<?> toggleActive(@PathVariable String productId) {
        try {
            return ResponseEntity.ok(productService.toggleActive(productId));
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }

    @DeleteMapping("/products/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable String productId) {
        try {
            productService.removeProduct(productId);
            return ResponseEntity.status(NO_CONTENT).build();
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }
}