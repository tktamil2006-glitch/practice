package com.example.task1.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.task1.Model.GroceryProduct;
import com.example.task1.Repository.GroceryRepository;

@Component
public class GroceryDAO {

    private final GroceryRepository repository;

    public GroceryDAO(GroceryRepository repository) {
        this.repository = repository;
    }

    public GroceryProduct addProduct(GroceryProduct product) {
        return repository.save(product);
    }

    public List<GroceryProduct> getAllProducts() {
        return repository.findAll();
    }

    public GroceryProduct getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found: " + id));
    }

    public GroceryProduct updateProduct(Long id, GroceryProduct product) {
        GroceryProduct old = getProductById(id);

        old.setProductName(product.getProductName());
        old.setCategory(product.getCategory());
        old.setBrand(product.getBrand());
        old.setUnit(product.getUnit());
        old.setPrice(product.getPrice());
        old.setStockQuantity(product.getStockQuantity());
        old.setExpiryDate(product.getExpiryDate());
        old.setAvailabilityStatus(product.getAvailabilityStatus());

        return repository.save(old);
    }

    public void deleteProduct(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Product not found: " + id);
        }

        repository.deleteById(id);
    }
}