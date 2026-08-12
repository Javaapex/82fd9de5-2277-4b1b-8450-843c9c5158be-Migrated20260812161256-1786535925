package com.example.product.model;

import com.example.product.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductRepositoryTest {

    @Mock
    private ConcurrentMap<Long, Product> products;

    @Mock
    private AtomicLong sequence;

    @InjectMocks
    private ProductRepository productRepository;

    @BeforeEach
    void setup() {
        when(sequence.incrementAndGet()).thenReturn(1L);
        when(products.get(any())).thenReturn(null);
    }

    @Test
    void testGetInstance() {
        ProductRepository instance = ProductRepository.getInstance();
        assertThat(instance).isSameAs(productRepository);
    }

    @Test
    void testFindAll() {
        Product product1 = new Product(null, "Laptop", "Business laptop", 899.99);
        Product product2 = new Product(null, "Keyboard", "Mechanical keyboard", 79.99);
        Product product3 = new Product(null, "Mouse", "Wireless mouse", 39.99);

        when(products.values()).thenReturn(List.of(product1, product2, product3));

        List<Product> result = productRepository.findAll();
        assertThat(result).hasSize(3);
        assertThat(result.get(0)).isEqualTo(product1);
        assertThat(result.get(1)).isEqualTo(product2);
        assertThat(result.get(2)).isEqualTo(product3);
    }

    @Test
    void testFindById() {
        Product product = new Product(null, "Laptop", "Business laptop", 899.99);
        when(products.get(1L)).thenReturn(product);

        Product result = productRepository.findById(1L);
        assertThat(result).isEqualTo(product);
    }

    @Test
    void testSave() {
        Product product = new Product(null, "Laptop", "Business laptop", 899.99);
        when(products.get(product.getId())).thenReturn(null);

        Product result = productRepository.save(product);
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(products.get(result.getId())).isEqualTo(result);
    }

    @Test
    void testSaveExistingProduct() {
        Product product = new Product(1L, "Laptop", "Business laptop", 899.99);
        when(products.get(product.getId())).thenReturn(product);

        Product result = productRepository.save(product);
        assertThat(result).isEqualTo(product);
    }

    @Test
    void testDelete() {
        Product product = new Product(1L, "Laptop", "Business laptop", 899.99);
        when(products.get(product.getId())).thenReturn(product);

        productRepository.delete(product.getId());
        assertThat(products.get(product.getId())).isNull();
    }

    @Test
    void testDeleteNonExistingProduct() {
        productRepository.delete(1L);
        assertThat(products.get(1L)).isNull();
    }

    @Test
    void testSaveNullProduct() {
        assertThrows(NullPointerException.class, () -> productRepository.save(null));
    }
}