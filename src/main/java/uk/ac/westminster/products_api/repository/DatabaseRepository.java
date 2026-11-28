package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.model.Product;

import java.util.List;
import java.util.Optional;

@Repository
public class DatabaseRepository implements ProductRepository {

    @Override
    public List<Product> findAllProducts() {
        // Suppose the logic has written there to execute all CRUD operation against
        // actual database like MySQL
        return List.of();
    }

    @Override
    public Optional<Product> findProductById(Long id) {
        // Suppose the logic has written there to execute all CRUD operation against
        // actual database like MySQL
        return Optional.empty();
    }

    @Override
    public Product saveProduct(Product product) {
        // Suppose the logic has written there to execute all CRUD operation against
        // actual database like MySQL
        return null;
    }

    @Override
    public boolean deleteProduct(Long id) {
        // Suppose the logic has written there to execute all CRUD operation against
        // actual database like MySQL
        return false;
    }

    @Override
    public List<Product> findByName(String name) {
        // Suppose the logic has written there to execute all CRUD operation against
        // actual database like MySQL
        return List.of();
    }

    @Override
    public List<String> getAllSummaries() {
        // Suppose the logic has written there to execute all CRUD operation against
        // actual database like MySQL
        return List.of();
    }
}
