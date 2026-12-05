package com.tasara.tasarabeauty.component;
import com.tasara.tasarabeauty.entity.user.User;
import com.tasara.tasarabeauty.dto.product.ProductDTO;
import com.tasara.tasarabeauty.entity.Product;
import com.tasara.tasarabeauty.entity.type.Role;
import org.springframework.stereotype.Component;

@Component
public class ProductDTOMapper {

    public static ProductDTO productListDTO(Product product) {
        if (product == null) {
            return null;
        }

        ProductDTO dto = new ProductDTO();

        dto.setId(product.getId());
        dto.setProductName(product.getProductName());
        dto.setCategory(product.getCategory());
        dto.setSubCategory(product.getSubCategory());
        dto.setImage1(product.getImage1());
        dto.setWeight(product.getWeight());
        dto.setWeightUnit(product.getWeightUnit());
        dto.setPrice(product.getPrice());
        dto.setDiscountPrice(product.getDiscountPrice());
        dto.setDiscountPercentage(product.getDiscountPercentage());
        dto.setThumbnailImage(product.getThumbnailImage());
        dto.setFeatured(product.getFeatured());
        dto.setAverageRating(product.getAverageRating());
        dto.setReviewCount(product.getReviewCount());

        return dto;

    }

    public static ProductDTO productsearchDTO(Product product) {
        if (product == null) {
            return null;
        }

        ProductDTO dto = new ProductDTO();

        dto.setBrand(product.getBrand());
        dto.setProductName(product.getProductName());
        dto.setSubCategory(product.getSubCategory());
        dto.setThumbnailImage(product.getThumbnailImage());
        dto.setDiscountPrice(product.getDiscountPrice());
        dto.setPrice(product.getPrice());
        dto.setAverageRating(product.getAverageRating());

        return dto;
    }

    public static ProductDTO productDetailDTO(Product product) {
        if(product == null) {
            return null;
        }
        ProductDTO dto = new ProductDTO();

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

    public static ProductDTO productAdminDTO(Product product) {
        User user = new User();
        if (product == null || user.getRole() != Role.ADMIN) {
            return null;
        }

        ProductDTO productadmindto = new ProductDTO();

        productadmindto.setId(product.getId());
        productadmindto.setProductName(product.getProductName());
        productadmindto.setShortDescription(product.getShortDescription());
        productadmindto.setFullDescription(product.getFullDescription());
        productadmindto.setCategory(product.getCategory());
        productadmindto.setSubCategory(product.getSubCategory());
        productadmindto.setPrice(product.getPrice());
        productadmindto.setDiscountPrice(product.getDiscountPrice());
        productadmindto.setDiscountPercentage(product.getDiscountPercentage());
        productadmindto.setStockQuantity(product.getStockQuantity());
        productadmindto.setInStock(product.getInStock());
        productadmindto.setThumbnailImage(product.getThumbnailImage());
        productadmindto.setImage1(product.getImage1());
        productadmindto.setImage2(product.getImage2());
        productadmindto.setImage3(product.getImage3());
        productadmindto.setSkinType(product.getSkinType());
        productadmindto.setHairType(product.getHairType());
        productadmindto.setShade(String.valueOf(product.getShade()));
        productadmindto.setColor(String.valueOf(product.getColor()));
        productadmindto.setFragrance(product.getFragrance());
        productadmindto.setIngredients(product.getIngredients());
        productadmindto.setUsageInstructions(product.getUsageInstructions());
        productadmindto.setBenefits(product.getBenefits());
        productadmindto.setWeight(product.getWeight());
        productadmindto.setWeightUnit(product.getWeightUnit());
        productadmindto.setVolume(product.getVolume());
        productadmindto.setSize(product.getSize());
        productadmindto.setAverageRating(product.getAverageRating());
        productadmindto.setReviewCount(product.getReviewCount());
        productadmindto.setActive(product.getActive());
        productadmindto.setFeatured(product.getFeatured());
        productadmindto.setCreatedAt(product.getCreatedAt());
        productadmindto.setUpdatedAt(product.getUpdatedAt());

        return productadmindto;

    }
}
