package com.example.ecommerce.controller;

import com.example.ecommerce.exception.ProductExistsException;
import com.example.ecommerce.exception.ProductNotFoundException;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://127.0.0.1:5500")

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/Availability")
    public ResponseEntity<?> getProductsByAvailability() {
        return ResponseEntity.ok(productService.getProductsByAvailability());
    }
    @GetMapping("/Category")
    public ResponseEntity getProductsByCategory(@RequestParam String category) {
        return ResponseEntity.ok(productService.getProductsByCategory(category));
    }
    @GetMapping("/Price")
    public ResponseEntity<?> getProductsWithPriceAbove(@RequestParam int price) {
        return ResponseEntity.ok(productService.getProductsWithPriceAbove(price));
    }
    @GetMapping("/Names")
    public ResponseEntity<?> getProductNames() {
        return ResponseEntity.ok(productService.getProductNames());
    }
    @GetMapping("/Count")
    public ResponseEntity<?> getCountOfProducts() {
        return ResponseEntity.ok(productService.getCountOfProducts());
    }

    @GetMapping("/Company")
    public ResponseEntity<?> existsByCompany(@RequestParam String company) {
        return ResponseEntity.ok(productService.existsByCompany(company));
    }
    @GetMapping("/available/check")
    public ResponseEntity<?> areAllProductsAvailable() {
        return ResponseEntity.ok(productService.areAllProductsAvailable());
    }
    @GetMapping("/first")
    public ResponseEntity<?> getFirstProduct() throws ProductNotFoundException {
        return ResponseEntity.ok(productService.getFirstProduct());
    }
    @GetMapping("/categories")
    public ResponseEntity<?> getUniqueProductsByCategory() {
        return ResponseEntity.ok(productService.getUniqueProductsByCategory());
    }
    @GetMapping("/expensive/{n}")
    public ResponseEntity<?> getExpensiveProducts(@PathVariable int n) {
        return ResponseEntity.ok(productService.getExpensiveProducts(n));
    }
    @GetMapping("/sort/price-asc")
    public ResponseEntity<?> sortbyPriceAsc() {
        return ResponseEntity.ok(productService.sortbyPriceAsc());
    }
    @GetMapping("/sort/price-desc")
    public ResponseEntity<?> sortByPriceDesc() {
        return ResponseEntity.ok(productService.sortByPriceDesc());
    }
    @GetMapping("/total-value")
    public ResponseEntity<?> getTotalProductsValue() {
        return ResponseEntity.ok(productService.getTotalProductsValue());
    }
    @GetMapping("/discounted-value")
    public ResponseEntity<?> getTotalProductsDiscountedValue() {
        return ResponseEntity.ok(productService.getTotalProductsDiscountedValue());
    }
    @GetMapping("/year")
    public ResponseEntity<?> getProductsAfterYear(@RequestParam int year) {
        return ResponseEntity.ok(productService.getProductsAfterYear(year));
    }
    @GetMapping("/available/price")
    public ResponseEntity<?> getAvailableProductsWithPriceAbove(@RequestParam int price) {
        return ResponseEntity.ok(productService.getAvailableProductsWithPriceAbove(price));
    }
    @PostMapping
    public ResponseEntity<?> save(@RequestBody Product product) throws ProductExistsException {
        return ResponseEntity.ok(productService.addProduct(product));
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) throws ProductNotFoundException {
        return ResponseEntity.ok(productService.getProductById(id));
    }
    @GetMapping("/")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(productService.getAllProducts());
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id,@RequestBody Product product) throws ProductNotFoundException {
        return ResponseEntity.ok(productService.updateProduct(id,product));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) throws ProductNotFoundException {
        return ResponseEntity.ok(productService.deleteProduct(id));
    }
    @GetMapping("/category/count")
    public ResponseEntity<?> countProductsInEachCategory() {
        return ResponseEntity.ok(productService.countProductsInEachCategory());
    }
    @GetMapping("/group/category")
    public ResponseEntity<?> groupByCategory() {
        return ResponseEntity.ok(productService.groupByCategory());
    }
}