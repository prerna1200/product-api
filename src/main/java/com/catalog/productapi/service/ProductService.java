package com.catalog.productapi.service;

import com.catalog.productapi.entity.Product;
import com.catalog.productapi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // Add Product
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // Get All Products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Get Product by ID
    public Product getProductById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update Product
    public Product updateProduct(Long id, Product newProduct) {
        Product existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(newProduct.getName());
            existing.setPrice(newProduct.getPrice());
            existing.setQuantity(newProduct.getQuantity());
            return repository.save(existing);
        }

        return null;
    }

    // Delete Product
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
}
