package com.inventory.inventorymanagementsystem.controller;

import com.inventory.inventorymanagementsystem.entity.Product;
import com.inventory.inventorymanagementsystem.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        return productService.updateProduct(id, productDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return productService.getProductsByCategory(category);
    }

    @GetMapping("/low-stock")
    public List<Product> getLowStockProducts() {
        return productService.getLowStockProducts();
    }

    @GetMapping("/total-value")
    public Double getTotalInventoryValue() {
        return productService.getTotalInventoryValue();
    }

    @GetMapping("/search/{name}")
    public List<Product> searchProducts(@PathVariable String name) {
        return productService.searchProducts(name);
    }

    @GetMapping("/price-under/{price}")
    public List<Product> getProductsUnderPrice(@PathVariable BigDecimal price) {
        return productService.getProductsUnderPrice(price);
    }

    @GetMapping("/price-range/{min}/{max}")
    public List<Product> getProductsInPriceRange(@PathVariable BigDecimal min,
                                                 @PathVariable BigDecimal max) {
        return productService.getProductsInPriceRange(min, max);
    }

    @GetMapping("/category-stats")
    public Map<String, Long> getCategoryStats() {
        return productService.getCategoryCount();
    }
}