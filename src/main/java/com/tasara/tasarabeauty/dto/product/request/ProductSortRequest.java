package com.tasara.tasarabeauty.dto.product.request;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductSortRequest {

    private String category;
    private String skinType;
    private String hairType;
    private String color;
    private LocalDate addedAt;
    private LocalDate updatedAt;
    private Double minPrice;
    private Double maxPrice;
    private Double minDiscountPercent;
    private Double maxDiscountPercent;
    private Double minRating;
    private Double maxRating;
    private Boolean featured;

}
