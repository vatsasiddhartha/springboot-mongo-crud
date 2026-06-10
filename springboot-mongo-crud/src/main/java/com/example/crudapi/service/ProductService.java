package com.example.crudapi.service;

import com.example.crudapi.dto.ProductRequest;
import com.example.crudapi.exception.DuplicateResourceException;
import com.example.crudapi.exception.ResourceNotFoundException;
import com.example.crudapi.model.Product;
import com.example.crudapi.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer — contains all business logic and delegates persistence
 * to {@link ProductRepository}.  Controllers should never call the
 * repository directly.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // ── Create ───────────────────────────────────────────────────────────────

    /**
     * Persist a new product.
     *
     * @throws DuplicateResourceException if a product with the same SKU already exists
     */
    public Product createProduct(ProductRequest request) {
        log.info("Creating product with SKU: {}", request.getSku());

        if (productRepository.existsBySku(request.getSku())) {
            throw new DuplicateResourceException("Product", "SKU", request.getSku());
        }

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .category(request.getCategory())
                .price(request.getPrice())
                .stockQuantity(request.getStockQuantity())
                .sku(request.getSku())
                .isAvailable(request.getIsAvailable() != null ? request.getIsAvailable() : true)
                .build();

        Product saved = productRepository.save(product);
        log.info("Product created with id: {}", saved.getId());
        return saved;
    }

    // ── Read ─────────────────────────────────────────────────────────────────

    /** Return every product in the collection. */
    public List<Product> getAllProducts() {
        log.info("Fetching all products");
        return productRepository.findAll();
    }

    /**
     * Return a single product by its MongoDB ObjectId.
     *
     * @throws ResourceNotFoundException if not found
     */
    public Product getProductById(String id) {
        log.info("Fetching product with id: {}", id);
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));
    }

    /** Return products belonging to the given category. */
    public List<Product> getProductsByCategory(String category) {
        log.info("Fetching products by category: {}", category);
        return productRepository.findByCategoryIgnoreCase(category);
    }

    /** Return only products that are currently available. */
    public List<Product> getAvailableProducts() {
        log.info("Fetching available products");
        return productRepository.findByIsAvailableTrue();
    }

    /** Full-text search across name and description fields. */
    public List<Product> searchProducts(String keyword) {
        log.info("Searching products with keyword: {}", keyword);
        return productRepository.searchByKeyword(keyword);
    }

    /** Return products within a price range [min, max]. */
    public List<Product> getProductsByPriceRange(Double minPrice, Double maxPrice) {
        log.info("Fetching products with price between {} and {}", minPrice, maxPrice);
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }

    // ── Update ───────────────────────────────────────────────────────────────

    /**
     * Update an existing product.
     *
     * @throws ResourceNotFoundException  if the product does not exist
     * @throws DuplicateResourceException if the new SKU conflicts with another product
     */
    public Product updateProduct(String id, ProductRequest request) {
        log.info("Updating product with id: {}", id);

        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));

        // Guard against SKU collision on a *different* document
        if (!existing.getSku().equals(request.getSku())
                && productRepository.existsBySku(request.getSku())) {
            throw new DuplicateResourceException("Product", "SKU", request.getSku());
        }

        existing.setName(request.getName());
        existing.setDescription(request.getDescription());
        existing.setCategory(request.getCategory());
        existing.setPrice(request.getPrice());
        existing.setStockQuantity(request.getStockQuantity());
        existing.setSku(request.getSku());
        existing.setIsAvailable(request.getIsAvailable());

        Product updated = productRepository.save(existing);
        log.info("Product updated with id: {}", updated.getId());
        return updated;
    }

    // ── Delete ───────────────────────────────────────────────────────────────

    /**
     * Permanently remove a product by id.
     *
     * @throws ResourceNotFoundException if not found
     */
    public void deleteProduct(String id) {
        log.info("Deleting product with id: {}", id);
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product", "id", id);
        }
        productRepository.deleteById(id);
        log.info("Product deleted with id: {}", id);
    }

    /** Remove every product from the collection (bulk delete). */
    public void deleteAllProducts() {
        log.warn("Deleting ALL products from the database");
        productRepository.deleteAll();
    }
}
