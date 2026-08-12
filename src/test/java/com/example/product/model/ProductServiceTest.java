package com.example.product.model;

import com.example.product.model.Product;
import com.example.product.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService productService;

    @BeforeEach
    void setup() {
        productService = new ProductService(repository);
    }

    @Test
    void findAll_ReturnsAllProducts_WhenRepositoryReturnsProducts() {
        // Given
        List<Product> products = List.of(new Product(), new Product());
        when(repository.findAll()).thenReturn(products);

        // When
        List<Product> result = productService.findAll();

        // Then
        assertThat(result).isEqualTo(products);
    }

    @Test
    void findAll_ReturnsEmptyList_WhenRepositoryReturnsEmptyList() {
        // Given
        when(repository.findAll()).thenReturn(List.of());

        // When
        List<Product> result = productService.findAll();

        // Then
        assertThat(result).isEmpty();
    }

    @Test
    void findById_ReturnsProduct_WhenRepositoryReturnsProduct() {
        // Given
        Product product = new Product();
        when(repository.findById(any())).thenReturn(product);

        // When
        Product result = productService.findById(1L);

        // Then
        assertThat(result).isEqualTo(product);
    }

    @Test
    void findById_ReturnsNull_WhenRepositoryReturnsNull() {
        // Given
        when(repository.findById(any())).thenReturn(null);

        // When
        Product result = productService.findById(1L);

        // Then
        assertThat(result).isNull();
    }

    @Test
    void save_ProductWithValidData_ReturnsSavedProduct() {
        // Given
        Product product = new Product();
        when(repository.save(any())).thenReturn(product);

        // When
        Product result = productService.save(product);

        // Then
        assertThat(result).isEqualTo(product);
    }

    @Test
    void save_ProductWithInvalidName_ThrowsIllegalArgumentException() {
        // Given
        Product product = new Product();
        product.setName(null);

        // When
        // Then
        assertThatThrownBy(() -> productService.save(product))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Product name is required");
    }

    @Test
    void save_ProductWithNegativePrice_ThrowsIllegalArgumentException() {
        // Given
        Product product = new Product();
        product.setPrice(-1.0);

        // When
        // Then
        assertThatThrownBy(() -> productService.save(product))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Product price cannot be negative");
    }

    @Test
    void delete_ProductIdIsPositive_DoesNotThrowException() {
        // Given
        productService.delete(1L);
    }

    @Test
    void delete_ProductIdIsNegative_ThrowsIllegalArgumentException() {
        // When
        // Then
        assertThatThrownBy(() -> productService.delete(-1L))
                .isInstanceOf(IllegalArgumentException.class);
    }
}