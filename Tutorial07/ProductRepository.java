package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    List<Product> findAllProducts();

    Optional<Product> findProductById(Long id);

    Product saveProduct(Product product);

    boolean deleteProduct(Long id);

    List<Product> findByName(String name);

    List<String> getAllSummaries();
}