package com.example.ecommerce.service;

import com.example.ecommerce.dto.ProductResponseDto;
import com.example.ecommerce.exception.ProductExistsException;
import com.example.ecommerce.exception.ProductNotFoundException;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;


import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 1. GET ALL
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 2. GET BY ID
    @Override
    public Product getProductById(int id) throws ProductNotFoundException {
        return productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("product not found"));
    }

    // 3. ADD PRODUCT
    @Override
    public Product addProduct(Product product) throws ProductExistsException {
        return productRepository.save(product);
    }

    // 4. UPDATE PRODUCT
    @Override
    public Product updateProduct(Product product) throws ProductNotFoundException {
        return productRepository.save(product);
    }
    @Override
    public Product updateProduct(int id, Product product) throws ProductNotFoundException {

        Product existingProduct = productRepository.findByName(product.getName())
                .orElseThrow(() -> new ProductNotFoundException("product not found"));

        product.setId(id);

        return productRepository.save(product);
    }


    // 5. DELETE PRODUCT
    @Override
    public boolean deleteProduct(int id) throws ProductNotFoundException {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("product not found"));

        productRepository.delete(product);

        return true;
    }
    public List<Product> getProductsByAvailability() {
        return productRepository.findByIsAvailableTrue();
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<Product> getProductsWithPriceAbove(int price) {
        return productRepository.findByMaxRetailPriceGreaterThan(price);
    }

    public List<String> getProductNames() {
        return productRepository.findAllProductNames();
    }

    public int getCountOfProducts() {
        return (int) productRepository.count();
    }

    public boolean existsByCompany(String company) {
        return productRepository.findAll().stream()
                .anyMatch(p -> p.getCompany().equals(company));
    }

    public boolean areAllProductsAvailable() {
        return productRepository.areAllProductsAvailable();
    }

    public Product getFirstProduct() throws ProductNotFoundException {
        return productRepository.findFirstProduct().orElseThrow(() -> new ProductNotFoundException("PRoduct not found"));
    }

    public List<String> getUniqueProductsByCategory() {
        return productRepository.findUniqueProductsByCategory();
    }

    public List<Product> getExpensiveProducts(int N) {
        return productRepository.findExpensiveProducts(N);
    }

    public List<Product> sortbyPriceAsc() {
        return productRepository.sortByPriceAsc();
    }

    public List<Product> sortByPriceDesc() {
        return productRepository.sortByPriceDesc();
    }

    public double getTotalProductsValue() {
        return productRepository.findTotalProductsValue();
    }

    public double getTotalProductsDiscountedValue() {
        return productRepository.findTotalDiscountedValue();
    }

    public List<ProductResponseDto> getProductsAfterYear(int year) {
        return productRepository.findByManufacturedYearGreaterThan(year)
                .stream()
                .map(product -> ProductResponseDto.convertToDto(product))
                .toList();
    }
    public List<Product> getAvailableProductsWithPriceAbove(int price) {
        return productRepository.findAvailableProductsWithPriceAbove(price);
    }

    public Map<String,Long> countProductsInEachCategory() {
        return productRepository.countProductsInEachCategory().stream()
                .collect(Collectors.toMap(
                        row -> (String) row[0],
                           row -> (Long) row[1]
                ));
    }
    public Map<String,List<Product>> groupByCategory(){
        return productRepository.findAll()
                .stream()
                .collect(Collectors.groupingBy(Product::getCategory));
    }
}
