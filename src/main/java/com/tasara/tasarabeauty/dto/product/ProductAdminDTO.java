package com.tasara.tasarabeauty.dto.product;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ProductAdminDTO {

    private String id;
    private String productName;
    private String shortDescription;
    private String fullDescription;
    private String category;
    private String subCategory;
    private Double price;
    private Double discountPrice;
    private Double discountPercentage;
    private Integer stockQuantity;
    private Boolean inStock;
    private String thumbnailImage;
    private String image1;
    private String image2;
    private String image3;
    private String skinType;
    private String hairType;
    private String shade;
    private String color;
    private String fragrance;
    private String ingredients;
    private String usageInstructions;
    private String benefits;
    private Double weight;
    private String weightUnit;
    private String volume;
    private String size;
    private Double averageRating;
    private Integer reviewCount;
    private Boolean active;
    private Boolean featured;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
