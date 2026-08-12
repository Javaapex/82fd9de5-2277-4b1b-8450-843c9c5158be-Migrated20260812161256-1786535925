package com.example.product.model;

import com.example.product.model.Product;
import com.example.product.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServletTest {

    @Mock
    private ProductService productService;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private ProductServlet productServlet;

    @BeforeEach
    public void setup() throws ServletException {
        productServlet.init();
    }

    @Test
    public void testListProducts() throws ServletException, IOException {
        // Given
        when(productService.findAll()).thenReturn(List.of(new Product()));

        // When
        productServlet.listProducts(request, response);

        // Then
        assertEquals(List.of(new Product()), request.getAttribute("products"));
    }

    @Test
    public void testListProductsEmpty() throws ServletException, IOException {
        // Given
        when(productService.findAll()).thenReturn(List.of());

        // When
        productServlet.listProducts(request, response);

        // Then
        assertEquals(List.of(), request.getAttribute("products"));
    }

    @Test
    public void testShowCreateForm() throws ServletException, IOException {
        // Given

        // When
        productServlet.showCreateForm(request, response);

        // Then
        assertEquals(new Product(), request.getAttribute("product"));
    }

    @Test
    public void testShowEditFormNotFound() throws ServletException, IOException {
        // Given
        when(productService.findById(any())).thenReturn(null);

        // When
        productServlet.showEditForm(request, response);

        // Then
        assertEquals(HttpServletResponse.SC_NOT_FOUND, response.getStatus());
    }

    @Test
    public void testSaveProduct() throws ServletException, IOException {
        // Given
        when(request.getParameter("name")).thenReturn("Test Product");
        when(request.getParameter("description")).thenReturn("Test Description");
        when(request.getParameter("price")).thenReturn("10.99");

        // When
        productServlet.saveProduct(request, response);

        // Then
        // No assertions needed as the method does not return anything
    }

    @Test
    public void testSaveProductId() throws ServletException, IOException {
        // Given
        when(request.getParameter("id")).thenReturn("1");
        when(request.getParameter("name")).thenReturn("Test Product");
        when(request.getParameter("description")).thenReturn("Test Description");
        when(request.getParameter("price")).thenReturn("10.99");

        // When
        productServlet.saveProduct(request, response);

        // Then
        // No assertions needed as the method does not return anything
    }

    @Test
    public void testDeleteProduct() throws ServletException, IOException {
        // Given

        // When
        productServlet.deleteProduct(request, response);

        // Then
        // No assertions needed as the method does not return anything
    }

    @Test
    public void testDoGetInvalidAction() throws ServletException, IOException {
        // Given
        when(request.getParameter("action")).thenReturn("invalid");

        // When
        productServlet.doGet(request, response);

        // Then
        // No assertions needed as the method does not return anything
    }

    @Test
    public void testDoPostInvalidAction() throws ServletException, IOException {
        // Given
        when(request.getParameter("action")).thenReturn("invalid");

        // When
        productServlet.doPost(request, response);

        // Then
        // No assertions needed as the method does not return anything
    }
}