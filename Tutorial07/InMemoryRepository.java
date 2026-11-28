package uk.ac.westminster.products_api.repository;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
@Primary
public class InMemoryRepository implements ProductRepository {

    // Keyed by id. LinkedHashMap keeps insertion order, so GET /products
    // returns products in the same order as before.
    private final Map<Long, Product> store = new LinkedHashMap<>();
    private Long nextId = 1L;

    public InMemoryRepository() {
        // Same seed products ProductService has today; save() assigns the ids.
        saveProduct(new DigitalProduct(null, "E-book", 9.99, "/dl/1", 4.2));
        saveProduct(new PhysicalProduct(null, "Mug", 8.50, 0.4, "10x10x12 cm"));
    }

    @Override
    public Product saveProduct(Product product) {
        if (product.getId() == null) {
            product.setId(nextId++);
        }
        store.put(product.getId(), product);
        return product;
    }

    @Override
    public List<Product> findAllProducts() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Product> findProductById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public boolean deleteProduct(Long id) {
        return store.remove(id) != null;
    }

    @Override
    public List<Product> findByName(String name) {
        return store.values().stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    @Override
    public List<String> getAllSummaries() {
        return store.values().stream()
                .map(Product::getSummary)
                .toList();
    }
}