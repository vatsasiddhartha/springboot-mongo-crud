package com.example.crudapi.repository;

import com.example.crudapi.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data MongoDB repository for Product documents.
 * Provides CRUD operations + custom query methods out of the box.
 */
@Repository
public interface ProductRepository extends MongoRepository<Product, String> {

    /** Find all products in a given category (case-insensitive). */
    List<Product> findByCategoryIgnoreCase(String category);

    /** Find a product by its unique SKU. */
    Optional<Product> findBySku(String sku);

    /** Check whether a product with the given SKU already exists. */
    boolean existsBySku(String sku);

    /** Find all available (in-stock) products. */
    List<Product> findByIsAvailableTrue();

    /** Full-text style search across name and description using a regex. */
    @Query("{ $or: [ { name: { $regex: ?0, $options: 'i' } }, "
         + "         { description: { $regex: ?0, $options: 'i' } } ] }")
    List<Product> searchByKeyword(String keyword);

    /** Find products whose price falls within [minPrice, maxPrice]. */
    List<Product> findByPriceBetween(Double minPrice, Double maxPrice);
}
