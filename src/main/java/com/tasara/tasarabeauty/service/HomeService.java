package com.tasara.tasarabeauty.service;

import com.tasara.tasarabeauty.component.ProductDTOMapper;
import com.tasara.tasarabeauty.dto.product.ProductDTO;
import com.tasara.tasarabeauty.entity.Product;
import com.tasara.tasarabeauty.dto.request.SortString;
import com.tasara.tasarabeauty.repository.ProductRepository;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomeService {


    private ProductDTO convertToDTO(Product product) {

        ProductDTO dto = new ProductDTO();

        dto.setProductName(product.getProductName());
        dto.setPrice(product.getPrice());
        dto.setDiscountPrice(product.getDiscountPrice());
        dto.setDiscountPercentage(product.getDiscountPercentage());
        dto.setThumbnailImage(product.getThumbnailImage());
        dto.setFeatured(product.getFeatured());
        dto.setAverageRating(product.getAverageRating());
        dto.setReviewCount(product.getReviewCount());
        dto.setCategory(product.getCategory());
        dto.setSubCategory(product.getSubCategory());
        return dto;
    }


    private final ProductRepository productRepository;

    public HomeService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductDTO> getHomeProducts() {
        return productRepository.findAll()
                .stream()
                .map(ProductDTOMapper :: productListDTO)
                .toList();
    }

    public List<ProductDTO> sortingProduct(SortString sort) {

        Specification<Product> spec = Specification.where(
                (root, query, cb) -> cb.isTrue(root.get("active"))
        );

        // Category
        if (sort.getCategory() != null && !sort.getCategory().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("category"), sort.getCategory()));
        }

        // Color
        if (sort.getColor() != null && !sort.getColor().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("color"), sort.getColor()));
        }

        if (sort.getFeatured() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("featured"), sort.getFeatured()));
        }
        // Hair Type
        if (sort.getHairType() != null && !sort.getHairType().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("hairType"), sort.getHairType()));
        }

        // Skin Type
        if (sort.getSkinType() != null && !sort.getSkinType().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("skinType"), sort.getSkinType()));
        }

        // Minimum Price
        if (sort.getMinPrice() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("price"), sort.getMinPrice()));
        }

        // Maximum Price
        if (sort.getMaxPrice() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("price"), sort.getMaxPrice()));
        }

        // Minimum Discount
        if (sort.getMinDiscountPercent() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(
                            root.get("discountPercentage"),
                            sort.getMinDiscountPercent()));
        }

        // Maximum Discount
        if (sort.getMaxDiscountPercent() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(
                            root.get("discountPercentage"),
                            sort.getMaxDiscountPercent()));
        }

        // Minimum Rating
        if (sort.getMinRating() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(
                            root.get("averageRating"),
                            sort.getMinRating()));
        }

        // Maximum Rating
        if (sort.getMaxRating() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(
                            root.get("averageRating"),
                            sort.getMaxRating()));
        }

        // Added Date
        if (sort.getCreatedAt() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("createdAt"), sort.getCreatedAt()));
        }

        // Updated Date
        if (sort.getUpdatedAt() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("updatedAt"), sort.getUpdatedAt()));
        }

        return productRepository.findAll(spec)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }
}
