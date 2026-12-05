package com.tasara.tasarabeauty.dto.product;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductCardDTO {

    private String id;
    private String brand = "TASARA";
    private String productName;
    private String category;
    private String subCategory;
    private String thumbnailImage;
    private String image1;
    private Double price;
    private Double discountPrice;
    private Double discountPercentage;
    private Double weight;
    private String weightUnit;
    private Boolean featured;
    private Double averageRating;
    private Integer reviewCount;

}
