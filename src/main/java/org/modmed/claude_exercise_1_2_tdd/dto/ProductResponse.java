package org.modmed.claude_exercise_1_2_tdd.dto;

import java.math.BigDecimal;

/**
 * DTO returned to the client for product data.
 */
public record ProductResponse(
        Long id,
        String name,
        BigDecimal price,
        Integer stock
) {}
