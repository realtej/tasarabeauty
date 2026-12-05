package com.tasara.tasarabeauty.dto.product.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductSearchRequest {

    private String id;
    private String productName;
    private String category;
    private String subCategory;
    private String skinType;
    private String hairType;
    private String shade;
    private String color;

}
