package com.tasara.tasarabeauty.controller;

import com.tasara.tasarabeauty.dto.product.request.ProductSearchRequest;
import com.tasara.tasarabeauty.dto.product.request.ProductSortRequest;
import com.tasara.tasarabeauty.exception.ResponseException;
import com.tasara.tasarabeauty.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("/tasara/products")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("")
    public ResponseEntity<?> getProducts() {
        try {
            return ResponseEntity.status(OK).body(productService.getHomeProducts());
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }

    @PostMapping("/sort")
    public ResponseEntity<?> sortProducts(@ModelAttribute ProductSortRequest sort) {
        try {
            return ResponseEntity.status(OK).body(productService.sortProducts(sort));
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }

    // [**] FILTER & SEARCH [**]

    @PostMapping("/search")
    public ResponseEntity<?> searchProduct(@ModelAttribute ProductSearchRequest searchObject) {
        try {
            return ResponseEntity.status(OK).body(productService.searchProduct(searchObject));
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }

    @GetMapping("/{productId}")
    public ResponseEntity<?> getProductById(@PathVariable String productId) {
        try {
            return ResponseEntity.status(OK).body(productService.findById(productId));
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }

    // [**] GET ALL PRODUCTS DETAILED [**]

    @GetMapping("/detail")
    public ResponseEntity<?> getProductDetail() {
        try {
            return ResponseEntity.status(OK).body(productService.getDetailProducts());
        } catch (ResponseException ex) {
            return ResponseEntity.status(ex.getStatus()).body(ex.getError());
        }
    }
}
