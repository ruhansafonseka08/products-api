package uk.ac.westminster.products_api.service;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.model.DigitalProduct;
import uk.ac.westminster.products_api.model.PhysicalProduct;
import uk.ac.westminster.products_api.model.Product;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAllProducts();
    }

    public Product getProductById(Long id) {
        Optional<Product> product = productRepository.findProductById(id);
        if (product.isPresent()) {
            return product.get();
        } else {
            throw new ProductNotFoundException(id);
        }
    }

    public Product addProduct(Product product) {
        if (product instanceof DigitalProduct) {
            ((DigitalProduct) product).applyDiscount(0.1);
        } else if (product instanceof PhysicalProduct) {
            ((PhysicalProduct) product).applyDiscount(0.15);
        }
        return productRepository.saveProduct(product);
    }

    public void deleteProductById(Long id) {
        boolean isExist = productRepository.deleteProduct(id);
        if (!isExist) {
            throw new ProductNotFoundException(id);
        }
    }

    public List<Product> getByName(String name) {
        return productRepository.findByName(name);
    }

    public List<String> getAllSummaries() {
        return productRepository.getAllSummaries();
    }
}