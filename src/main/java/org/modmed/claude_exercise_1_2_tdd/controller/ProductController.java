package org.modmed.claude_exercise_1_2_tdd.controller;

import jakarta.validation.Valid;
import org.modmed.claude_exercise_1_2_tdd.dto.ProductRequest;
import org.modmed.claude_exercise_1_2_tdd.dto.ProductResponse;
import org.modmed.claude_exercise_1_2_tdd.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for managing products in the e-commerce platform.
 *
 * <p>Provides full CRUD operations under {@code /api/products}.
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * Returns all products.
     *
     * @return 200 OK with list of products
     */
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAll() {
        log.debug("Entering getAll");
        List<ProductResponse> products = productService.findAll();
        log.debug("Exiting getAll, count={}", products.size());
        return ResponseEntity.ok(products);
    }

    /**
     * Returns a single product by its id.
     *
     * @param id the product id
     * @return 200 OK with the product, or 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getById(@PathVariable Long id) {
        log.debug("Entering getById, id={}", id);
        ProductResponse product = productService.findById(id);
        log.debug("Exiting getById, id={}", id);
        return ResponseEntity.ok(product);
    }

    /**
     * Creates a new product.
     *
     * @param request validated product data
     * @return 201 Created with the new product
     */
    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
        log.debug("Entering create, name={}", request.name());
        ProductResponse created = productService.create(request);
        log.debug("Exiting create, id={}", created.id());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Updates an existing product.
     *
     * @param id      the product id
     * @param request validated updated product data
     * @return 200 OK with the updated product, or 404 if not found
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request) {
        log.debug("Entering update, id={}", id);
        ProductResponse updated = productService.update(id, request);
        log.debug("Exiting update, id={}", id);
        return ResponseEntity.ok(updated);
    }

    /**
     * Deletes a product by its id.
     *
     * @param id the product id
     * @return 204 No Content, or 404 if not found
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.debug("Entering delete, id={}", id);
        productService.delete(id);
        log.debug("Exiting delete, id={}", id);
        return ResponseEntity.noContent().build();
    }
}
