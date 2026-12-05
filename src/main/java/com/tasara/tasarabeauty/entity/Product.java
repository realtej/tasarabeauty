package com.tasara.tasarabeauty.entity;

import com.tasara.tasarabeauty.entity.type.ProductColor;
import com.tasara.tasarabeauty.entity.type.ProductShade;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Getter              // Generates all getters
@Setter              // Generates all setters
@AllArgsConstructor  // Generates constructor with all fields
public class Product {

    @Id
    @Column(name = "id", nullable = false, unique = true)
    private String id;

    @Column(name = "productName", nullable = false, length = 150)
    private String productName;

    @Column(name = "shortDescription", length = 500)
    private String shortDescription;

    @Column(name = "fullDescription", columnDefinition = "TEXT")
    private String fullDescription;

    // Category & Brand
    @Column(name = "category", nullable = false, length = 100)
    private String category;

    @Column(name = "subCategory", length = 100)
    private String subCategory;

    @Column(name = "brand", length = 100)
    private String brand;

    // Pricing
    @Column(name = "price", nullable = false)
    private Double price;

    @Column(name = "discountPrice")
    private Double discountPrice;

    @Column(name = "discountPercentage")
    private Double discountPercentage;

    // Inventory
    @Column(name = "stockQuantity")
    private Integer stockQuantity;

    @Column(name = "inStock")
    private Boolean inStock;

    // Product Images
    @Column(name = "thumbnailImage", length = 500)
    private String thumbnailImage;

    @Column(name = "image1", length = 500)
    private String image1;

    @Column(name = "image2", length = 500)
private String image2;

    @Column(name = "image3", length = 500)
    private String image3;

    // Beauty Specific
    @Column(name = "skinType", length = 100)
    private String skinType;

    @Column(name = "hairType", length = 100)
    private String hairType;

    @Enumerated(EnumType.STRING)
    @Column(name = "shade", length = 100)
    private ProductShade shade;

    @Enumerated(EnumType.STRING)
    @Column(name = "color", length = 100)
    private ProductColor color;

    @Column(name = "fragrance", length = 100)
    private String fragrance;

    // Product Specifications
    @Column(name = "ingredients", columnDefinition = "TEXT")
    private String ingredients;

    @Column(name = "usageInstructions", columnDefinition = "TEXT")
    private String usageInstructions;

    @Column(name = "benefits", columnDefinition = "TEXT")
    private String benefits;

    // Physical Details
    @Column(name = "weight")
    private Double weight;

    @Column(name = "weightUnit", length = 10)
    private String weightUnit;

    @Column(name = "volume", length = 50)
    private String volume;

    @Column(name = "size", length = 50)
    private String size;

    // Ratings
    @Column(name = "averageRating")
    private Double averageRating;

    @Column(name = "reviewCount")
    private Integer reviewCount;

    // Status
    @Column(name = "active")
    private Boolean active;

    @Column(name = "featured")
    private Boolean featured;

    // Audit
    @Column(name = "createdAt", nullable = false, updatable = false,
            columnDefinition = "DATETIME(6) DEFAULT CURRENT_TIMESTAMP(6)")
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "updatedAt")
    @UpdateTimestamp   // Hibernate auto-manages this too — no manual code needed
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    private Product() {

    }

}