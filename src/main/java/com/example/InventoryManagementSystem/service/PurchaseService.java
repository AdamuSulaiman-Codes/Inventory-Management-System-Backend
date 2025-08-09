package com.example.InventoryManagementSystem.service;

import com.example.InventoryManagementSystem.model.Product;
import com.example.InventoryManagementSystem.model.Purchase;
import com.example.InventoryManagementSystem.repo.ProductRepository;
import com.example.InventoryManagementSystem.repo.PurchaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;

@Service
public class PurchaseService {
    @Autowired
    private PurchaseRepository purchaseRepository;

    @Autowired
    private ProductRepository productRepository;

    public List<Purchase> getAllPurchases() {
        return purchaseRepository.findAll();
    }

    public String addPurchaseToProduct(Long productId, Purchase purchase) {
        try {
            Product product = productRepository.findById(productId).orElse(null);

            if (product == null) {
                return "Product with ID " + productId + " not found.";
            }

            if (purchase.getQuantity() <= 0 || purchase.getUnitCost() < 0) {
                return "Quantity must be positive and unit cost cannot be negative.";
            }

            purchase.setProduct(product);
            purchase.setTotalCost(purchase.getUnitCost() * purchase.getQuantity());
            product.setStock(product.getStock() + purchase.getQuantity());
            product.getPurchases().add(purchase);

            productRepository.save(product);
            return "Purchase added successfully to product ID " + productId;

        } catch (Exception e) {
            return "Error occurred while adding purchase: " + e.getMessage();
        }
    }

    public boolean updatePurchase(Long productId, Long purchaseId, Purchase updatedPurchase) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product with ID " + productId + " not found."));

        if (updatedPurchase.getQuantity() <= 0 || updatedPurchase.getUnitCost() < 0) {
            throw new IllegalArgumentException("Quantity must be positive and unit cost cannot be negative.");
        }

        List<Purchase> purchases = product.getPurchases();

        for (Purchase purchase : purchases) {
            if (purchase.getPurchaseId().equals(purchaseId)) {
                int quantityDiff = updatedPurchase.getQuantity() - purchase.getQuantity();
                int newStock = product.getStock() + quantityDiff;

                if (newStock < 0) {
                    throw new IllegalArgumentException("Stock cannot be negative after this update.");
                }

                purchase.setDate(updatedPurchase.getDate());
                purchase.setQuantity(updatedPurchase.getQuantity());
                purchase.setUnitCost(updatedPurchase.getUnitCost());
                purchase.setTotalCost(updatedPurchase.getQuantity() * updatedPurchase.getUnitCost());
                purchase.setSupplier(updatedPurchase.getSupplier());

                product.setStock(newStock);
                productRepository.save(product);
                return true;
            }
        }

        return false;
    }

    public Boolean deletePurchase(Long productId, Long purchaseId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product with ID " + productId + " not found."));

        List<Purchase> purchases = product.getPurchases();
        Iterator<Purchase> iterator = purchases.iterator();

        while (iterator.hasNext()) {
            Purchase purchase = iterator.next();
            if (purchase.getPurchaseId().equals(purchaseId)) {
                int newStock = product.getStock() - purchase.getQuantity();

                if (newStock < 0) {
                    throw new IllegalArgumentException("Deleting this purchase would result in negative stock.");
                }

                iterator.remove();
                product.setStock(newStock);
                productRepository.save(product);
                return true;
            }
        }

        return false;
    }

}
