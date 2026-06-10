package com.example.crudapi;

import com.example.crudapi.dto.ProductRequest;
import com.example.crudapi.exception.DuplicateResourceException;
import com.example.crudapi.exception.ResourceNotFoundException;
import com.example.crudapi.model.Product;
import com.example.crudapi.repository.ProductRepository;
import com.example.crudapi.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ProductService Unit Tests")
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product sampleProduct;
    private ProductRequest sampleRequest;

    @BeforeEach
    void setUp() {
        sampleProduct = Product.builder()
                .id("abc123")
                .name("Laptop Pro")
                .description("High-performance laptop")
                .category("Electronics")
                .price(999.99)
                .stockQuantity(50)
                .sku("LAP-001")
                .isAvailable(true)
                .build();

        sampleRequest = ProductRequest.builder()
                .name("Laptop Pro")
                .description("High-performance laptop")
                .category("Electronics")
                .price(999.99)
                .stockQuantity(50)
                .sku("LAP-001")
                .isAvailable(true)
                .build();
    }

    // ── Create ────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("createProduct - should create and return product")
    void createProduct_success() {
        when(productRepository.existsBySku("LAP-001")).thenReturn(false);
        when(productRepository.save(any(Product.class))).thenReturn(sampleProduct);

        Product result = productService.createProduct(sampleRequest);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("Laptop Pro");
        assertThat(result.getSku()).isEqualTo("LAP-001");
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    @DisplayName("createProduct - should throw DuplicateResourceException for duplicate SKU")
    void createProduct_duplicateSku_throwsException() {
        when(productRepository.existsBySku("LAP-001")).thenReturn(true);

        assertThatThrownBy(() -> productService.createProduct(sampleRequest))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("LAP-001");

        verify(productRepository, never()).save(any());
    }

    // ── Read ──────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("getAllProducts - should return list of products")
    void getAllProducts_success() {
        when(productRepository.findAll()).thenReturn(List.of(sampleProduct));

        List<Product> result = productService.getAllProducts();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Laptop Pro");
    }

    @Test
    @DisplayName("getProductById - should return product when found")
    void getProductById_found() {
        when(productRepository.findById("abc123")).thenReturn(Optional.of(sampleProduct));

        Product result = productService.getProductById("abc123");

        assertThat(result.getId()).isEqualTo("abc123");
    }

    @Test
    @DisplayName("getProductById - should throw ResourceNotFoundException when not found")
    void getProductById_notFound_throwsException() {
        when(productRepository.findById("xyz")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.getProductById("xyz"))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("xyz");
    }

    // ── Update ────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("updateProduct - should update and return product")
    void updateProduct_success() {
        when(productRepository.findById("abc123")).thenReturn(Optional.of(sampleProduct));
        when(productRepository.save(any(Product.class))).thenReturn(sampleProduct);

        Product result = productService.updateProduct("abc123", sampleRequest);

        assertThat(result).isNotNull();
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    @DisplayName("updateProduct - should throw ResourceNotFoundException when product not found")
    void updateProduct_notFound_throwsException() {
        when(productRepository.findById("notexist")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.updateProduct("notexist", sampleRequest))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ── Delete ────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("deleteProduct - should delete product when found")
    void deleteProduct_success() {
        when(productRepository.existsById("abc123")).thenReturn(true);
        doNothing().when(productRepository).deleteById("abc123");

        assertThatCode(() -> productService.deleteProduct("abc123"))
                .doesNotThrowAnyException();

        verify(productRepository, times(1)).deleteById("abc123");
    }

    @Test
    @DisplayName("deleteProduct - should throw ResourceNotFoundException when not found")
    void deleteProduct_notFound_throwsException() {
        when(productRepository.existsById("ghost")).thenReturn(false);

        assertThatThrownBy(() -> productService.deleteProduct("ghost"))
                .isInstanceOf(ResourceNotFoundException.class);

        verify(productRepository, never()).deleteById(any());
    }
}
