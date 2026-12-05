package com.tasara.tasarabeauty.service;

import com.tasara.tasarabeauty.mapper.ProductMapper;
import com.tasara.tasarabeauty.dto.product.ProductAdminDTO;
import com.tasara.tasarabeauty.dto.product.ProductCardDTO;
import com.tasara.tasarabeauty.dto.product.ProductDetailsDTO;
import com.tasara.tasarabeauty.dto.product.request.ProductSearchRequest;
import com.tasara.tasarabeauty.dto.product.request.ProductSortRequest;
import com.tasara.tasarabeauty.entity.Product;
import com.tasara.tasarabeauty.exception.ResponseException;
import com.tasara.tasarabeauty.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;

    // Find By I'd
    public Optional<Product> findById(String id) {
        return productRepository.findById(id);
    }

    // Add Object
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // Remove Object
    public void removeProduct(String productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResponseException(HttpStatus.NOT_FOUND, "Product not found"));

        productRepository.delete(product);
    }

    // Search && Criteria Builder
    public List<ProductCardDTO> searchProduct(ProductSearchRequest search) {
        Specification<Product> spec = Specification.where(
                (root, query, cb) -> cb.isTrue(root.get("active"))
        );

        if (search.getId() != null && !search.getId().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("id"), search.getId()));
        }

        if (search.getProductName() != null && !search.getProductName().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("productName")), search.getProductName().toLowerCase() + "%"));
        }

        if (search.getCategory() != null && !search.getCategory().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.lower(root.get("category")), search.getCategory().toLowerCase()));
        }

        if (search.getSubCategory() != null && !search.getSubCategory().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.lower(root.get("subCategory")), search.getSubCategory().toLowerCase()));
        }

        if (search.getColor() != null && !search.getColor().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.lower(root.get("color")), search.getColor().toLowerCase()));
        }

        if (search.getShade() != null && !search.getShade().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.lower(root.get("shade")), search.getShade().toLowerCase()));
        }

        if (search.getSkinType() != null && !search.getSkinType().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.lower(root.get("skinType")), search.getSkinType().toLowerCase()));
        }

        if (search.getHairType() != null && !search.getHairType().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(cb.lower(root.get("hairType")), search.getHairType().toLowerCase()));
        }

        return productRepository.findAll(spec)
                .stream()
                .map(ProductMapper::toCartDTO)
                .toList();
    }

    // Home grid ( from HomeService)
    public List<ProductCardDTO> getHomeProducts() {
        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toCartDTO)
                .toList();
    }

    // Sort + filter( from HomeService)
    public List<ProductCardDTO> sortProducts(ProductSortRequest sort) {
        Specification<Product> spec = Specification.where(
                (root, query, cb) -> cb.isTrue(root.get("active"))
        );

        if (sort.getCategory() != null && !sort.getCategory().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("category"), sort.getCategory()));
        }

        if (sort.getColor() != null && !sort.getColor().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("color"), sort.getColor()));
        }

        if (sort.getFeatured() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("featured"), sort.getFeatured()));
        }

        if (sort.getHairType() != null && !sort.getHairType().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("hairType"), sort.getHairType()));
        }

        if (sort.getSkinType() != null && !sort.getSkinType().isBlank()) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("skinType"), sort.getSkinType()));
        }

        if (sort.getMinPrice() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("price"), sort.getMinPrice()));
        }

        if (sort.getMaxPrice() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("price"), sort.getMaxPrice()));
        }

        if (sort.getMinDiscountPercent() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(
                            root.get("discountPercentage"),
                            sort.getMinDiscountPercent()));
        }

        if (sort.getMaxDiscountPercent() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(
                            root.get("discountPercentage"),
                            sort.getMaxDiscountPercent()));
        }

        if (sort.getMinRating() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(
                            root.get("averageRating"),
                            sort.getMinRating()));
        }

        if (sort.getMaxRating() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(
                            root.get("averageRating"),
                            sort.getMaxRating()));
        }

        if (sort.getAddedAt() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("addedAt"), sort.getAddedAt()));
        }

        if (sort.getUpdatedAt() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("updatedAt"), sort.getUpdatedAt()));
        }

        return productRepository.findAll(spec)
                .stream()
                .map(ProductMapper::toCartDTO)
                .toList();
    }

    // Detailed Products
    public List<ProductDetailsDTO> getDetailProducts() {
        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toDetailsDTO)
                .toList();
    }

    // Admin Detailed Products
    public List<ProductAdminDTO> getProductsAdminDTO() {
        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toAdminDTO)
                .toList();
    }


    public Product toggleFeatured(String productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResponseException(HttpStatus.NOT_FOUND, "Product not found"));

        boolean currentlyFeatured = Boolean.TRUE.equals(product.getFeatured());

        product.setFeatured(!currentlyFeatured);

        return productRepository.save(product);
    }

    public Product toggleStock(String productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResponseException(HttpStatus.NOT_FOUND, "Product not found"));

        boolean currentlyInStock = Boolean.TRUE.equals(product.getInStock());
        product.setInStock(!currentlyInStock);

        return productRepository.save(product);
    }

    public Product toggleActive(String productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResponseException(HttpStatus.NOT_FOUND, "Product not found"));

        boolean currentStatus = Boolean.TRUE.equals(product.getActive());
        product.setActive(!currentStatus);

        return productRepository.save(product);
    }
}
