package org.modmed.claude_exercise_1_2_tdd.service;

import org.modmed.claude_exercise_1_2_tdd.dto.ProductRequest;
import org.modmed.claude_exercise_1_2_tdd.dto.ProductResponse;

import java.util.List;

/**
 * Business logic contract for product management.
 */
public interface ProductService {

    List<ProductResponse> findAll();

    ProductResponse findById(Long id);

    ProductResponse create(ProductRequest request);

    ProductResponse update(Long id, ProductRequest request);

    void delete(Long id);
}
