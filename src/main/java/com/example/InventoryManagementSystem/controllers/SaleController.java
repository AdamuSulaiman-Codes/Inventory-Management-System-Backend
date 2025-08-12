package com.example.InventoryManagementSystem.controllers;

import com.example.InventoryManagementSystem.DataTransferObjects.SaleDTO;
import com.example.InventoryManagementSystem.SaleMapper;
import com.example.InventoryManagementSystem.model.Sale;
import com.example.InventoryManagementSystem.service.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class SaleController {

    @Autowired
    private SaleService saleService;

    @GetMapping("/sales")
    public ResponseEntity<?> getAllSales() {
        List<Sale> sales = saleService.getAllSales();
        if (sales.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No sales found.");
        }
        List<SaleDTO> saleDTOs = sales.stream().map(SaleMapper::toDTO).toList();
        return ResponseEntity.ok(saleDTOs);
    }

    @PostMapping("/products/{productId}/sales")
    public ResponseEntity<?> addSaleToProduct(@PathVariable Long productId, @RequestBody Sale sale) {
        try {
            Sale savedSale = saleService.addSaleToProduct(productId, sale);
            return ResponseEntity.status(HttpStatus.CREATED).body("Sale added successfully with ID: " + savedSale.getSaleId());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred while adding the sale.");
        }
    }
    @PutMapping("/product/{productId}/sale/{saleId}")
    public ResponseEntity<?> updateSale(
            @PathVariable Long productId,
            @PathVariable Long saleId,
            @RequestBody Sale updatedSale) {
        try {
            boolean updated = saleService.updateSale(productId, saleId, updatedSale);
            if (updated) {
                return ResponseEntity.ok("Sale updated successfully.");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Sale not found for this product.");
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred while updating the sale.");
        }
    }

    @DeleteMapping("/product/{productId}/sale/{saleId}")
    public ResponseEntity<?> deleteSale(
            @PathVariable Long productId,
            @PathVariable Long saleId) {
        try {
            boolean deleted = saleService.deleteSale(productId, saleId);
            if (deleted) {
                return ResponseEntity.ok("Sale deleted successfully.");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Sale not found for this product.");
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred while deleting the sale.");
        }
    }

}
