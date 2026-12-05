package com.tasara.tasarabeauty.dto.request;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;

@Getter
@Setter
@AllArgsConstructor
public class SearchString {

    private String id;
    private String productName;
    private String category;
    private String subCategory;
    private String skinType;
    private String hairType;
    private String shade;
    private String color;

}