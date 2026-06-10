package com.example.crudapi.controller;

import com.example.crudapi.dto.ApiResponse;
import com.example.crudapi.dto.ProductRequest;
import com.example.crudapi.model.Product;
import com.example.crudapi.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller exposing all CRUD endpoints for the Product resource.
 *
 * Base path: /api/products
 */
@Slf4j
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // ── CREATE ───────────────────────────────────────────────────────────────

    /**
     * POST /api/products
     * Create a new product.
     */
    @PostMapping
    public ResponseEntity<ApiResponse<Product>> createProduct(
            @Valid @RequestBody ProductRequest request) {

        log.info("POST /api/products - Creating product: {}", request.getName());
        Product product = productService.createProduct(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Product created successfully", product));
    }

    // ── READ (collection) ────────────────────────────────────────────────────

    /**
     * GET /api/products
     * Retrieve all products (optionally filter by category, availability, or keyword).
     *
     * Query params:
     *   ?category=Electronics
     *   ?available=true
     *   ?keyword=laptop
     *   ?minPrice=100&maxPrice=500
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<Product>>> getAllProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Boolean available,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice) {

        List<Product> products;

        if (keyword != null && !keyword.isBlank()) {
            log.info("GET /api/products?keyword={}", keyword);
            products = productService.searchProducts(keyword);
        } else if (category != null && !category.isBlank()) {
            log.info("GET /api/products?category={}", category);
            products = productService.getProductsByCategory(category);
        } else if (Boolean.TRUE.equals(available)) {
            log.info("GET /api/products?available=true");
            products = productService.getAvailableProducts();
        } else if (minPrice != null && maxPrice != null) {
            log.info("GET /api/products?minPrice={}&maxPrice={}", minPrice, maxPrice);
            products = productService.getProductsByPriceRange(minPrice, maxPrice);
        } else {
            log.info("GET /api/products - all products");
            products = productService.getAllProducts();
        }

        return ResponseEntity.ok(
                ApiResponse.success("Products retrieved successfully", products, products.size()));
    }

    // ── READ (single) ────────────────────────────────────────────────────────

    /**
     * GET /api/products/{id}
     * Retrieve a single product by MongoDB ObjectId.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getProductById(@PathVariable String id) {
        log.info("GET /api/products/{}", id);
        Product product = productService.getProductById(id);
        return ResponseEntity.ok(ApiResponse.success("Product retrieved successfully", product));
    }

    // ── UPDATE ───────────────────────────────────────────────────────────────

    /**
     * PUT /api/products/{id}
     * Replace an existing product entirely.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> updateProduct(
            @PathVariable String id,
            @Valid @RequestBody ProductRequest request) {

        log.info("PUT /api/products/{}", id);
        Product updated = productService.updateProduct(id, request);
        return ResponseEntity.ok(ApiResponse.success("Product updated successfully", updated));
    }

    // ── DELETE (single) ──────────────────────────────────────────────────────

    /**
     * DELETE /api/products/{id}
     * Remove a product by id.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable String id) {
        log.info("DELETE /api/products/{}", id);
        productService.deleteProduct(id);
        return ResponseEntity.ok(ApiResponse.success("Product deleted successfully", null));
    }

    // ── DELETE (all) ─────────────────────────────────────────────────────────

    /**
     * DELETE /api/products
     * Remove every product (use with caution!).
     */
    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAllProducts() {
        log.warn("DELETE /api/products - deleting ALL products");
        productService.deleteAllProducts();
        return ResponseEntity.ok(ApiResponse.success("All products deleted successfully", null));
    }
}
