
package com.example.task1.Controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.task1.Model.GroceryProduct;
import com.example.task1.Service.GroceryService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/grocery-products")
public class GroceryController {

    public final GroceryService service;

    public GroceryController(GroceryService service) {
        this.service = service;
    }

    @GetMapping("/hello")
    public String name() {
        return "Hello world";
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GroceryProduct addProduct(
            @RequestBody GroceryProduct product) {
        return service.addProduct(product);
    }

    @GetMapping
    public List<GroceryProduct> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public GroceryProduct getById(@PathVariable Long id) {
        return service.getProductById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        try {
            service.deleteProduct(id);
            return "Deleted successfully";
        } catch (Exception e) {
            return "Error deleting product";
        }
    }

    @PutMapping("/{id}")
    public GroceryProduct updateProduct(
            @PathVariable Long id,
            @RequestBody GroceryProduct product) {
        return service.updateProduct(id, product);
    }

    @GetMapping("/category/{category}")
    public List<GroceryProduct> getByCategory(
            @PathVariable String category) {
        return service.getAllProducts().stream()
                .filter(product -> category.equalsIgnoreCase(
                        product.getCategory()))
                .collect(Collectors.toList());
    }

    @GetMapping("/brand/{brand}")
    public List<GroceryProduct> getByBrand(
            @PathVariable String brand) {
        return service.getAllProducts().stream()
                .filter(product -> brand.equalsIgnoreCase(
                        product.getBrand()))
                .collect(Collectors.toList());
    }

    @GetMapping("/price/above/{amount}")
    public List<GroceryProduct> getByPriceAbove(
            @PathVariable Double amount) {
        return service.getAllProducts().stream()
                .filter(product -> product.getPrice() != null
                        && product.getPrice() > amount)
                .collect(Collectors.toList());
    }

    @GetMapping("/stock/above/{quantity}")
    public List<GroceryProduct> getByStockAbove(
            @PathVariable Integer quantity) {
        return service.getAllProducts().stream()
                .filter(product -> product.getStockQuantity() != null
                        && product.getStockQuantity() > quantity)
                .collect(Collectors.toList());
    }
}
