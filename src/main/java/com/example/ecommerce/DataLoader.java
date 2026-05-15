package com.example.ecommerce;

import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.util.CsvParser;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
    private final ProductRepository productRepository;
    private final CsvParser csvParser;

    public DataLoader(ProductRepository productRepository,CsvParser csvParser) {
        this.productRepository = productRepository;
        this.csvParser = csvParser;
    }

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() > 0)
            return;
        List<Product> products = csvParser.getProductsFromCsv();
        productRepository.saveAll(products);
    }
}
