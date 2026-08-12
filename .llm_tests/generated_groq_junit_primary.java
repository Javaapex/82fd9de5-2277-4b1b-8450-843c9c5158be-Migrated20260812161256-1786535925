package com.example.product.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.io.Serializable;

@ExtendWith(MockitoExtension.class)
public class ProductTest {

    @Mock
    private Product product;

    @InjectMocks
    private Product productInstance;

    @BeforeEach
    void setup() {
        productInstance = new Product();
    }

    @Test
    void testProductConstructorWithValidValues() {
        Long id = 1L;
        String name = "Test Product";
        String description = "This is a test product";
        double price = 10.99;

        productInstance = new Product(id, name, description, price);

        assertEquals(id, productInstance.getId());
        assertEquals(name, productInstance.getName());
        assertEquals(description, productInstance.getDescription());
        assertEquals(price, productInstance.getPrice());
    }

    @Test
    void testProductConstructorWithNullValues() {
        Long id = null;
        String name = null;
        String description = null;
        double price = 0.0;

        assertThrows(NullPointerException.class, () -> new Product(id, name, description, price));
    }

    @Test
    void testGetId() {
        Long id = 1L;
        productInstance.setId(id);

        assertEquals(id, productInstance.getId());
    }

    @Test
    void testSetId() {
        Long id = 1L;
        productInstance.setId(id);

        assertEquals(id, productInstance.getId());
    }

    @Test
    void testGetName() {
        String name = "Test Product";
        productInstance.setName(name);

        assertEquals(name, productInstance.getName());
    }

    @Test
    void testSetName() {
        String name = "Test Product";
        productInstance.setName(name);

        assertEquals(name, productInstance.getName());
    }

    @Test
    void testGetDescription() {
        String description = "This is a test product";
        productInstance.setDescription(description);

        assertEquals(description, productInstance.getDescription());
    }

    @Test
    void testSetDescription() {
        String description = "This is a test product";
        productInstance.setDescription(description);

        assertEquals(description, productInstance.getDescription());
    }

    @Test
    void testGetPrice() {
        double price = 10.99;
        productInstance.setPrice(price);

        assertEquals(price, productInstance.getPrice());
    }

    @Test
    void testSetPrice() {
        double price = 10.99;
        productInstance.setPrice(price);

        assertEquals(price, productInstance.getPrice());
    }
}