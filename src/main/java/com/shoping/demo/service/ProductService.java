package com.shoping.demo.service;

import com.shoping.demo.entity.Product;
import com.shoping.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product create(Product product) {
        return productRepository.save(product);
    }

    public Product update(Long id, Product newProduct) {
        Product old = getById(id);
        old.setName(newProduct.getName());
        old.setDescription(newProduct.getDescription());
        old.setPrice(newProduct.getPrice());
        old.setStock(newProduct.getStock());
        return productRepository.save(old);
    }

    public void delete(Long id) {
        productRepository.deleteById(id);
    }
}