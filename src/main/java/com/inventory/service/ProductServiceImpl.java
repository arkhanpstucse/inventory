package com.inventory.service;

import com.inventory.exception.InvalidSkuFormatException;
import com.inventory.exception.ProductNotFoundException;
import com.inventory.exception.SkuAlreadyExistsException;
import com.inventory.model.Product;
import com.inventory.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private static final Pattern SKU_PATTERN = Pattern.compile("^SKU-[A-Za-z0-9]{8}$");

    @Override
    public Product createProduct(Product product) {
        log.debug("Creating new product with SKU: {}", product.getSku());

        // Validate SKU format
        validateSkuFormat(product.getSku());

        // Check if SKU already exists
        if (productRepository.existsBySku(product.getSku())) {
            log.warn("Attempted to create product with existing SKU: {}", product.getSku());
            throw new SkuAlreadyExistsException(product.getSku());
        }

        Product savedProduct = productRepository.save(product);
        log.info("Product created successfully with ID: {} and SKU: {}",
                savedProduct.getId(), savedProduct.getSku());

        return savedProduct;
    }

    @Override
    public List<Product> getAllProducts() {
        log.debug("Fetching all products");
        List<Product> products = productRepository.findAll();
        log.info("Retrieved {} products", products.size());
        return products;
    }

    @Override
    public Product getProductById(Long id) {
        log.debug("Fetching product with ID: {}", id);
        return productRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Product not found with ID: {}", id);
                    return new ProductNotFoundException(id);
                });
    }

    @Override
    public Product updateProduct(Long id, Product productDetails) {
        log.debug("Updating product with ID: {}", id);

        Product existingProduct = getProductById(id);

        // SKU cannot be changed
        if (!existingProduct.getSku().equals(productDetails.getSku())) {
            log.warn("Attempted to change SKU for product ID: {} from {} to {}",
                    id, existingProduct.getSku(), productDetails.getSku());
            throw new InvalidSkuFormatException("SKU cannot be changed for existing product");
        }

        // Update fields
        existingProduct.setName(productDetails.getName());
        existingProduct.setDescription(productDetails.getDescription());
        existingProduct.setPrice(productDetails.getPrice());
        existingProduct.setQuantity(productDetails.getQuantity());
        existingProduct.setStatus(productDetails.getStatus());

        Product updatedProduct = productRepository.save(existingProduct);
        log.info("Product updated successfully with ID: {}", id);

        return updatedProduct;
    }

    @Override
    public void deleteProduct(Long id) {
        log.debug("Deleting product with ID: {}", id);

        Product product = getProductById(id);
        productRepository.delete(product);

        log.info("Product deleted successfully with ID: {}", id);
    }

    private void validateSkuFormat(String sku) {
        if (sku == null || !SKU_PATTERN.matcher(sku).matches()) {
            log.warn("Invalid SKU format: {}", sku);
            throw new InvalidSkuFormatException(sku, "SKU must start with 'SKU-' followed by 8 alphanumeric characters");
        }
    }
}