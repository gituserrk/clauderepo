package org.modmed.claude_exercise_1_2_tdd.exception;

/**
 * Thrown when a product cannot be found by the given id.
 */
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Product not found with id: " + id);
    }
}
