
package com.example.productmanager.service;

import com.example.productmanager.exception.DuplicateProductException;
import com.example.productmanager.exception.ProductNotFoundException;
import com.example.productmanager.model.Product;
import com.example.productmanager.model.ProductDetails;
import com.example.productmanager.repository.ProductRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAll() {
        return repository.findAll(Sort.by("name"));
    }

    public List<Product> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public Product getById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found: " + id));
    }

    @Transactional
    public Product add(Product product) {
        // save() would silently overwrite an existing ID, so check first
        if (repository.existsById(product.getId())) {
            throw new DuplicateProductException("Product already exists: " + product.getId());
        }
        return repository.save(product);
    }

    @Transactional
    public Product update(int id, ProductDetails details) {
        Product product = getById(id);
        product.setName(details.name());
        product.setPrice(details.price());
        product.setQuantity(details.quantity());
        return product; // saved automatically when the transaction commits
    }

    @Transactional
    public void delete(int id) {
        repository.delete(getById(id));
    }
}