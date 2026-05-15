package com.example.ecommerce.repository;


import com.example.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {


    Optional<Product> findByName(String name);
    List<Product> findByIsAvailableTrue();
    List<Product> findByCategory(String category);
    List<Product> findByMaxRetailPriceGreaterThan(int maxRetailPrice);

    @Query("Select name from Product")
    List<String> findAllProductNames();

    @Query(value = "Select * from products Limit 1",nativeQuery = true)
    Optional<Product> findFirstProduct();

    @Query("SELECT DISTINCT p.category FROM Product p")
    List<String> findUniqueProductsByCategory();

    @Query(value = "SELECT * FROM products ORDER BY max_Retail_Price DESC LIMIT :n",nativeQuery = true)
    List<Product> findExpensiveProducts(int n);

    @Query("FROM Product p ORDER BY p.maxRetailPrice ASC")
    List<Product> sortByPriceAsc();

    @Query("FROM Product p ORDER BY p.maxRetailPrice DESC")
    List<Product> sortByPriceDesc();

    @Query("Select SUM(maxRetailPrice) from Product")
    double findTotalProductsValue();

    @Query("SELECT SUM(p.maxRetailPrice - (p.maxRetailPrice * p.discountPercentage / 100)) FROM Product p")
    Double findTotalDiscountedValue();

    List<Product> findByManufacturedYearGreaterThan(int ManufacturedYear);

    @Query(value = "SELECT * FROM products WHERE is_available = true AND max_retail_price > :maxRetailPrice", nativeQuery = true)
    List<Product> findAvailableProductsWithPriceAbove(int maxRetailPrice);

    @Query(value = "SELECT category, COUNT(*) FROM products GROUP BY category ", nativeQuery = true)
    List<Object[]> countProductsInEachCategory();
    @Query("SELECT COUNT(p) = 0 FROM Product p WHERE isAvailable = false")
    boolean areAllProductsAvailable();
    @Query("SELECT COUNT(p) = 0 FROM Product p WHERE company = :company")
    boolean existsByCompany(String company);

}












/* import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {
    private final List<Product> products;

    public ProductRepository() throws IOException {
        products = new ArrayList<>();
    }
    public List<Product> getAll(){
        return products;
    }
    public Optional<Product> FIndById(int id){
        return products.stream()
                .filter(c -> c.getId() == id)
                .findFirst();
    }
    public Product save(Product product){
        products.add(product);
        return product;
    }
    public Product update(int id, Product product){
       products.replaceAll(p -> p.getId() == id ? product : p);
       return product;
    }
    public boolean delete(int id){
       return products.removeIf(p -> p.getId() == id);
    }
    public boolean delete(Product product){
        return products.removeIf(p -> p.getId() == product.getId());
    }



}
 */
