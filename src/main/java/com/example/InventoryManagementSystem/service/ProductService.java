package com.example.InventoryManagementSystem.service;

import com.example.InventoryManagementSystem.model.Product;
import com.example.InventoryManagementSystem.model.Purchase;
import com.example.InventoryManagementSystem.model.Sale;
import com.example.InventoryManagementSystem.repo.ProductRepository;
import com.example.InventoryManagementSystem.repo.PurchaseRepository;
import com.example.InventoryManagementSystem.repo.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private PurchaseRepository purchaseRepository;

    @Autowired
    private SaleRepository saleRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public void addNewProduct(Product product) {
        productRepository.save(product);
    }

    public void loadData() {
        Product product1 = new Product(null, "Giant", "Defy Advanced 1", "Road Bike", 1800.0, 10, null, null);
        Product product2 = new Product(null, "Trek", "Marlin 7", "Mountain Bike", 950.0, 15, null, null);
        Product product3 = new Product(null, "Specialized", "Sirrus X 4.0", "Hybrid Bike", 1200.0, 8, null, null);
        Product product4 = new Product(null, "Cannondale", "Trail 5", "Mountain Bike", 850.0, 20, null, null);
        Product product5 = new Product(null, "Bianchi", "Oltre XR4", "Road Bike", 5000.0, 5, null, null);

        productRepository.saveAll(Arrays.asList(product1, product2, product3, product4, product5));

        // --- Purchases (some products get purchased multiple times) ---
        purchaseRepository.saveAll(Arrays.asList(
                new Purchase(null, new Date(), 5, 1700.0, 8500.0, "Speedy Supplies Ltd", "Defy Advanced 1", "Giant", product1),
                new Purchase(null, new Date(), 3, 1750.0, 5250.0, "Urban Bike Importers", "Defy Advanced 1", "Giant", product1),

                new Purchase(null, new Date(), 7, 900.0, 6300.0, "Mountain Gear Co", "Marlin 7", "Trek", product2),
                new Purchase(null, new Date(), 4, 880.0, 3520.0, "Cycle World Supplies", "Marlin 7", "Trek", product2),
                new Purchase(null, new Date(), 6, 920.0, 5520.0, "Peak Bikes Ltd", "Marlin 7", "Trek", product2),

                new Purchase(null, new Date(), 4, 1100.0, 4400.0, "City Cycle Warehouse", "Sirrus X 4.0", "Specialized", product3),

                new Purchase(null, new Date(), 10, 800.0, 8000.0, "Outdoor Adventure Imports", "Trail 5", "Cannondale", product4),
                new Purchase(null, new Date(), 12, 820.0, 9840.0, "Cycling Nation", "Trail 5", "Cannondale", product4),

                new Purchase(null, new Date(), 3, 4800.0, 14400.0, "Luxury Bikes Co", "Oltre XR4", "Bianchi", product5)
        ));

        // --- Sales (some products have many sales, some fewer) ---
        saleRepository.saveAll(Arrays.asList(
                new Sale(null, new Date(), 2, 1900.0, "John Doe", "john@example.com", "Defy Advanced 1", "Giant", product1),
                new Sale(null, new Date(), 1, 1850.0, "Alice Brown", "alice@example.com", "Defy Advanced 1", "Giant", product1),
                new Sale(null, new Date(), 1, 1880.0, "David Green", "david@example.com", "Defy Advanced 1", "Giant", product1),

                new Sale(null, new Date(), 3, 1000.0, "Jane Smith", "jane@example.com", "Marlin 7", "Trek", product2),
                new Sale(null, new Date(), 2, 980.0, "Michael White", "mike@example.com", "Marlin 7", "Trek", product2),
                new Sale(null, new Date(), 1, 970.0, "Chris Black", "chris@example.com", "Marlin 7", "Trek", product2),
                new Sale(null, new Date(), 2, 990.0, "Sophia Hill", "sophia@example.com", "Marlin 7", "Trek", product2),

                new Sale(null, new Date(), 1, 1300.0, "Bob Johnson", "bob@example.com", "Sirrus X 4.0", "Specialized", product3),
                new Sale(null, new Date(), 2, 1280.0, "Clara Lee", "clara@example.com", "Sirrus X 4.0", "Specialized", product3),

                new Sale(null, new Date(), 5, 900.0, "Ethan Adams", "ethan@example.com", "Trail 5", "Cannondale", product4),
                new Sale(null, new Date(), 3, 880.0, "Mia Scott", "mia@example.com", "Trail 5", "Cannondale", product4),
                new Sale(null, new Date(), 2, 890.0, "Liam Clark", "liam@example.com", "Trail 5", "Cannondale", product4),

                new Sale(null, new Date(), 1, 5200.0, "Olivia Evans", "olivia@example.com", "Oltre XR4", "Bianchi", product5)
        ));
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public void updateProduct(Long id, Product product) {
        Product savedProduct = productRepository.findById(id).orElse(null);

        savedProduct.setBrand(product.getBrand());
        savedProduct.setStock(product.getStock());
        savedProduct.setCategory(product.getCategory());
        savedProduct.setUnitPrice(product.getUnitPrice());
        savedProduct.setModel(product.getModel());

        productRepository.save(savedProduct);

    }
}
