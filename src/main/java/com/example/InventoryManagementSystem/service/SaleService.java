package com.example.InventoryManagementSystem.service;

import com.example.InventoryManagementSystem.model.Product;
import com.example.InventoryManagementSystem.model.Sale;
import com.example.InventoryManagementSystem.repo.ProductRepository;
import com.example.InventoryManagementSystem.repo.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;

@Service
public class SaleService {

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private ProductRepository productRepository;

    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    public Sale addSaleToProduct(Long productId, Sale sale) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product with ID " + productId + " not found."));

        if (sale.getQuantity() <= 0 || sale.getPrice() < 0) {
            throw new IllegalArgumentException("Quantity must be positive and price cannot be negative.");
        }

        if (product.getStock() < sale.getQuantity()) {
            throw new IllegalArgumentException("Not enough stock available for this sale.");
        }

        if (sale.getPrice() == 0) {
            sale.setPrice(product.getUnitPrice() * sale.getQuantity());
        }

        product.setStock(product.getStock() - sale.getQuantity());

        sale.setProduct(product);
        Sale savedSale = saleRepository.save(sale);

        product.getSales().add(savedSale);
        productRepository.save(product);

        return savedSale;
    }

    public boolean updateSale(Long productId, Long saleId, Sale updatedSale) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product with ID " + productId + " not found."));

        if (updatedSale.getQuantity() <= 0 || updatedSale.getPrice() < 0) {
            throw new IllegalArgumentException("Quantity must be positive and price cannot be negative.");
        }

        List<Sale> sales = product.getSales();
        for (Sale sale : sales) {
            if (sale.getSaleId().equals(saleId)) {
                int quantityDiff = updatedSale.getQuantity() - sale.getQuantity();
                int newStock = product.getStock() - quantityDiff;

                if (newStock < 0) {
                    throw new IllegalArgumentException("Stock cannot be negative after this update.");
                }

                sale.setDate(updatedSale.getDate());
                sale.setQuantity(updatedSale.getQuantity());
                sale.setCustomerName(updatedSale.getCustomerName());
                sale.setEmail(updatedSale.getEmail());
                sale.setPrice(updatedSale.getPrice() > 0
                        ? updatedSale.getPrice()
                        : product.getUnitPrice() * updatedSale.getQuantity());

                product.setStock(newStock);
                saleRepository.save(sale);
                productRepository.save(product);
                return true;
            }
        }

        return false;
    }

    public boolean deleteSale(Long productId, Long saleId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product with ID " + productId + " not found."));

        List<Sale> sales = product.getSales();
        Iterator<Sale> iterator = sales.iterator();

        while (iterator.hasNext()) {
            Sale sale = iterator.next();
            if (sale.getSaleId().equals(saleId)) {
                product.setStock(product.getStock() + sale.getQuantity());
                iterator.remove();
                saleRepository.deleteById(saleId);
                productRepository.save(product);
                return true;
            }
        }

        return false;
    }

}
