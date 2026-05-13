package org.modmed.claude_exercise_1_2_tdd.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.modmed.claude_exercise_1_2_tdd.dto.ProductRequest;
import org.modmed.claude_exercise_1_2_tdd.dto.ProductResponse;
import org.modmed.claude_exercise_1_2_tdd.exception.ProductNotFoundException;
import org.modmed.claude_exercise_1_2_tdd.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Unit tests for {@link ProductController} using MockMvc.
 *
 * <p>The service layer is mocked; only the web layer is loaded via {@code @WebMvcTest}.
 */
@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ProductService productService;

    // -------------------------------------------------------------------------
    // Helpers
    // -------------------------------------------------------------------------

    private ProductResponse sampleResponse() {
        return new ProductResponse(1L, "Laptop", new BigDecimal("999.99"), 10);
    }

    private ProductRequest validRequest() {
        return new ProductRequest("Laptop", new BigDecimal("999.99"), 10);
    }

    // -------------------------------------------------------------------------
    // GET /api/products
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("GET /api/products - successfully fetch all products")
    void getAllProducts_returnsListWithOk() throws Exception {
        when(productService.findAll()).thenReturn(List.of(sampleResponse()));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Laptop"))
                .andExpect(jsonPath("$[0].price").value(999.99))
                .andExpect(jsonPath("$[0].stock").value(10));

        verify(productService).findAll();
    }

    // -------------------------------------------------------------------------
    // GET /api/products/{id}
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("GET /api/products/{id} - successfully fetch product by id")
    void getProductById_returnsProductWithOk() throws Exception {
        when(productService.findById(1L)).thenReturn(sampleResponse());

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Laptop"))
                .andExpect(jsonPath("$.price").value(999.99))
                .andExpect(jsonPath("$.stock").value(10));

        verify(productService).findById(1L);
    }

    @Test
    @DisplayName("GET /api/products/{id} - return 404 when product does not exist")
    void getProductById_returns404WhenNotFound() throws Exception {
        when(productService.findById(99L)).thenThrow(new ProductNotFoundException(99L));

        mockMvc.perform(get("/api/products/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Product not found with id: 99"));

        verify(productService).findById(99L);
    }

    // -------------------------------------------------------------------------
    // POST /api/products
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("POST /api/products - successfully create product")
    void createProduct_returnsCreatedWithProduct() throws Exception {
        when(productService.create(any(ProductRequest.class))).thenReturn(sampleResponse());

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validRequest())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Laptop"))
                .andExpect(jsonPath("$.price").value(999.99))
                .andExpect(jsonPath("$.stock").value(10));

        verify(productService).create(any(ProductRequest.class));
    }

    @Test
    @DisplayName("POST /api/products - validation failure when product name is too short")
    void createProduct_returns400WhenNameTooShort() throws Exception {
        ProductRequest invalid = new ProductRequest("ab", new BigDecimal("10.00"), 5);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(productService);
    }

    @Test
    @DisplayName("POST /api/products - validation failure when price is negative")
    void createProduct_returns400WhenPriceIsNegative() throws Exception {
        ProductRequest invalid = new ProductRequest("Laptop", new BigDecimal("-1.00"), 5);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(productService);
    }

    // -------------------------------------------------------------------------
    // PUT /api/products/{id}
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("PUT /api/products/{id} - successfully update product")
    void updateProduct_returnsUpdatedProduct() throws Exception {
        ProductRequest request = new ProductRequest("Laptop Pro", new BigDecimal("1299.99"), 5);
        ProductResponse updated = new ProductResponse(1L, "Laptop Pro", new BigDecimal("1299.99"), 5);
        when(productService.update(eq(1L), any(ProductRequest.class))).thenReturn(updated);

        mockMvc.perform(put("/api/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Laptop Pro"))
                .andExpect(jsonPath("$.price").value(1299.99))
                .andExpect(jsonPath("$.stock").value(5));

        verify(productService).update(eq(1L), any(ProductRequest.class));
    }

    // -------------------------------------------------------------------------
    // DELETE /api/products/{id}
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("DELETE /api/products/{id} - successfully delete product")
    void deleteProduct_returnsNoContent() throws Exception {
        doNothing().when(productService).delete(1L);

        mockMvc.perform(delete("/api/products/1"))
                .andExpect(status().isNoContent());

        verify(productService).delete(1L);
    }
}
