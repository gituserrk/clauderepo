package org.modmed.claude_exercise_1_2_tdd.service;

import org.modmed.claude_exercise_1_2_tdd.dto.ProductRequest;
import org.modmed.claude_exercise_1_2_tdd.dto.ProductResponse;
import org.modmed.claude_exercise_1_2_tdd.entity.Product;
import org.modmed.claude_exercise_1_2_tdd.exception.ProductNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-memory implementation of {@link ProductService}.
 */
@Service
public class ProductServiceImpl implements ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    private final Map<Long, Product> store = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong(1);

    @Override
    public List<ProductResponse> findAll() {
        log.debug("Entering findAll");
        List<ProductResponse> result = store.values().stream().map(this::toResponse).toList();
        log.debug("Exiting findAll, count={}", result.size());
        return result;
    }

    @Override
    public ProductResponse findById(Long id) {
        log.debug("Entering findById, id={}", id);
        Product product = store.get(id);
        if (product == null) {
            throw new ProductNotFoundException(id);
        }
        log.debug("Exiting findById, id={}", id);
        return toResponse(product);
    }

    @Override
    public ProductResponse create(ProductRequest request) {
        log.debug("Entering create, name={}", request.name());
        Long id = idSequence.getAndIncrement();
        Product product = new Product(id, request.name(), request.price(), request.stock());
        store.put(id, product);
        log.debug("Exiting create, id={}", id);
        return toResponse(product);
    }

    @Override
    public ProductResponse update(Long id, ProductRequest request) {
        log.debug("Entering update, id={}", id);
        if (!store.containsKey(id)) {
            throw new ProductNotFoundException(id);
        }
        Product product = new Product(id, request.name(), request.price(), request.stock());
        store.put(id, product);
        log.debug("Exiting update, id={}", id);
        return toResponse(product);
    }

    @Override
    public void delete(Long id) {
        log.debug("Entering delete, id={}", id);
        if (!store.containsKey(id)) {
            throw new ProductNotFoundException(id);
        }
        store.remove(id);
        log.debug("Exiting delete, id={}", id);
    }

    private ProductResponse toResponse(Product p) {
        return new ProductResponse(p.getId(), p.getName(), p.getPrice(), p.getStock());
    }
}
