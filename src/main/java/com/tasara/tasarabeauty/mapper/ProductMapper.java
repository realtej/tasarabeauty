package com.tasara.tasarabeauty.mapper;

import com.tasara.tasarabeauty.dto.product.ProductAdminDTO;
import com.tasara.tasarabeauty.dto.product.ProductCardDTO;
import com.tasara.tasarabeauty.dto.product.ProductDetailsDTO;
import com.tasara.tasarabeauty.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public static ProductCardDTO toCartDTO(Product product) {
        if (product == null) {
            return null;
        }

        ProductCardDTO dto = new ProductCardDTO();

        dto.setId(product.getId());
        dto.setBrand(product.getBrand());
        dto.setProductName(product.getProductName());
        dto.setCategory(product.getCategory());
        dto.setSubCategory(product.getSubCategory());
        dto.setImage1(product.getImage1());
        dto.setThumbnailImage(product.getThumbnailImage());
        dto.setWeight(product.getWeight());
        dto.setWeightUnit(product.getWeightUnit());
        dto.setPrice(product.getPrice());
        dto.setDiscountPrice(product.getDiscountPrice());
        dto.setDiscountPercentage(product.getDiscountPercentage());
        dto.setFeatured(product.getFeatured());
        dto.setAverageRating(product.getAverageRating());
        dto.setReviewCount(product.getReviewCount());

        return dto;
    }

    public static ProductDetailsDTO toDetailsDTO(Product product) {
        if (product == null) {
            return null;
        }

        ProductDetailsDTO dto = new ProductDetailsDTO();

        dto.setId(product.getId());
        dto.setProductName(product.getProductName());
        dto.setShortDescription(product.getShortDescription());
        dto.setFullDescription(product.getFullDescription());
        dto.setCategory(product.getCategory());
        dto.setSubCategory(product.getSubCategory());
        dto.setPrice(product.getPrice());
        dto.setDiscountPrice(product.getDiscountPrice());
        dto.setDiscountPercentage(product.getDiscountPercentage());
        dto.setThumbnailImage(product.getThumbnailImage());
        dto.setImage1(product.getImage1());
        dto.setImage2(product.getImage2());
        dto.setImage3(product.getImage3());
        dto.setSkinType(product.getSkinType());
        dto.setHairType(product.getHairType());
        dto.setShade(String.valueOf(product.getShade()));
        dto.setColor(String.valueOf(product.getColor()));
        dto.setFragrance(product.getFragrance());
        dto.setIngredients(product.getIngredients());
        dto.setUsageInstructions(product.getUsageInstructions());
        dto.setBenefits(product.getBenefits());
        dto.setWeight(product.getWeight());
        dto.setWeightUnit(product.getWeightUnit());
        dto.setVolume(product.getVolume());
        dto.setSize(product.getSize());
        dto.setAverageRating(product.getAverageRating());
        dto.setReviewCount(product.getReviewCount());
        dto.setFeatured(product.getFeatured());
        dto.setInStock(product.getInStock());
        dto.setStockQuantity(product.getStockQuantity());

        return dto;
    }

    /**
     * Caller (service/controller layer) is responsible for verifying the
     * requester is an admin before invoking this mapper. Role checks do not
     * belong in a stateless mapper.
     */
    public static ProductAdminDTO toAdminDTO(Product product) {
        if (product == null) {
            return null;
        }

        ProductAdminDTO dto = new ProductAdminDTO();

        dto.setId(product.getId());
        dto.setProductName(product.getProductName());
        dto.setShortDescription(product.getShortDescription());
        dto.setFullDescription(product.getFullDescription());
        dto.setCategory(product.getCategory());
        dto.setSubCategory(product.getSubCategory());
        dto.setPrice(product.getPrice());
        dto.setDiscountPrice(product.getDiscountPrice());
        dto.setDiscountPercentage(product.getDiscountPercentage());
        dto.setStockQuantity(product.getStockQuantity());
        dto.setInStock(product.getInStock());
        dto.setThumbnailImage(product.getThumbnailImage());
        dto.setImage1(product.getImage1());
        dto.setImage2(product.getImage2());
        dto.setImage3(product.getImage3());
        dto.setSkinType(product.getSkinType());
        dto.setHairType(product.getHairType());
        dto.setShade(String.valueOf(product.getShade()));
        dto.setColor(String.valueOf(product.getColor()));
        dto.setFragrance(product.getFragrance());
        dto.setIngredients(product.getIngredients());
        dto.setUsageInstructions(product.getUsageInstructions());
        dto.setBenefits(product.getBenefits());
        dto.setWeight(product.getWeight());
        dto.setWeightUnit(product.getWeightUnit());
        dto.setVolume(product.getVolume());
        dto.setSize(product.getSize());
        dto.setAverageRating(product.getAverageRating());
        dto.setReviewCount(product.getReviewCount());
        dto.setActive(product.getActive());
        dto.setFeatured(product.getFeatured());
        dto.setCreatedAt(product.getCreatedAt());
        dto.setUpdatedAt(product.getUpdatedAt());

        return dto;
    }
}
