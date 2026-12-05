package com.example.task1.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.task1.DAO.GroceryDAO;
import com.example.task1.Model.GroceryProduct;

@Service
public class GroceryService {

    private final GroceryDAO dao;

    public GroceryService(GroceryDAO dao) {
        this.dao = dao;
    }

    public GroceryProduct addProduct(GroceryProduct product) {
        return dao.addProduct(product);
    }

    public List<GroceryProduct> getAllProducts() {
        return dao.getAllProducts();
    }

    public GroceryProduct getProductById(Long id) {
        return dao.getProductById(id);
    }

    public GroceryProduct updateProduct(Long id, GroceryProduct product) {
        return dao.updateProduct(id, product);
    }

    public void deleteProduct(Long id) {
        dao.deleteProduct(id);
    }
}