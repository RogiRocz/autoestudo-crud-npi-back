package com.example.app.controller;

import com.example.app.config.SecurityConfig;
import com.example.app.model.Product;
import com.example.app.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
@Import(SecurityConfig.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void getAllProducts_ShouldReturnOk() throws Exception {
        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk());
    }

    @Test
    public void getProductById_WhenProductExists_ShouldReturnProduct() throws Exception {
        Product product = new Product();
        product.setId(1L);
        product.setName("Test Product");
        product.setPrice(10.0);
        product.setCategory("Test Category");

        given(productService.getProductById(1L)).willReturn(Optional.of(product));

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test Product"));
    }

    @Test
    public void getProductById_WhenProductDoesNotExist_ShouldReturnNotFound() throws Exception {
        given(productService.getProductById(1L)).willReturn(Optional.empty());

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void createProduct_ShouldReturnCreated() throws Exception {
        Product productToCreate = new Product();
        productToCreate.setName("New Product");
        productToCreate.setPrice(19.99);
        productToCreate.setCategory("New Category");

        Product savedProduct = new Product();
        savedProduct.setId(1L);
        savedProduct.setName("New Product");
        savedProduct.setPrice(19.99);
        savedProduct.setCategory("New Category");

        given(productService.createProduct(any(Product.class))).willReturn(savedProduct);

        mockMvc.perform(post("/api/products")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(productToCreate)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("New Product"));
    }

    @Test
    public void updateProduct_WhenProductExists_ShouldReturnOk() throws Exception {
        Product productToUpdate = new Product();
        productToUpdate.setName("Updated Product");
        productToUpdate.setPrice(99.99);
        productToUpdate.setCategory("Updated Category");

        given(productService.updateProduct(eq(1L), any(Product.class)))
                .willReturn(Optional.of(productToUpdate));

        mockMvc.perform(put("/api/products/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(productToUpdate)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Product"));
    }

    @Test
    public void updateProduct_WhenProductDoesNotExist_ShouldReturnNotFound() throws Exception {
        Product productToUpdate = new Product();
        productToUpdate.setName("Updated Product");
        productToUpdate.setPrice(99.99);
        productToUpdate.setCategory("Updated Category");

        given(productService.updateProduct(eq(1L), any(Product.class)))
                .willReturn(Optional.empty());

        mockMvc.perform(put("/api/products/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(productToUpdate)))
                .andExpect(status().isNotFound());
    }

    @Test
    public void deleteProduct_WhenProductExists_ShouldReturnNoContent() throws Exception {
        given(productService.deleteProduct(1L)).willReturn(true);

        mockMvc.perform(delete("/api/products/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    public void deleteProduct_WhenProductDoesNotExist_ShouldReturnNotFound() throws Exception {
        given(productService.deleteProduct(1L)).willReturn(false);

        mockMvc.perform(delete("/api/products/1"))
                .andExpect(status().isNotFound());
    }
}
