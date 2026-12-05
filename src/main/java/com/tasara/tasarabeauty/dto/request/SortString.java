
package com.tasara.tasarabeauty.dto.request;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;

@Getter
@Setter
@AllArgsConstructor
public class SortString {

    private String category;
    private String skinType;
    private String hairType;
    private String color;
    private LocalDate createdAt;
    private LocalDate UpdatedAt;
    private Double minPrice;
    private Double maxPrice;
    private Double minDiscountPercent;
    private Double maxDiscountPercent;
    private Double minRating;
    private Double maxRating;
    private Boolean featured;

    SortString(){    }
}
