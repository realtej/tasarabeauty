package com.tasara.tasarabeauty.dto.product;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDetailsDTO {

    private String id;
    private String productName;
    private String shortDescription;
    private String fullDescription;
    private String category;
    private String subCategory;
    private Double price;
    private Double discountPrice;
    private Double discountPercentage;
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
    private Boolean featured;
    private Boolean inStock;
    private Integer stockQuantity;

}
