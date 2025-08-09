package com.example.InventoryManagementSystem.controllers;

import com.example.InventoryManagementSystem.DataTransferObjects.PurchaseDTO;
import com.example.InventoryManagementSystem.PurchaseMapper;
import com.example.InventoryManagementSystem.model.Purchase;
import com.example.InventoryManagementSystem.service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class PurchaseController {

    @Autowired
    private PurchaseService purchaseService;

    @GetMapping("/purchases")
    public ResponseEntity<List<PurchaseDTO>> getAllPurchases() {
        try {
            List<Purchase> purchases = purchaseService.getAllPurchases();
            List<PurchaseDTO> purchaseDTOs = purchases.stream()
                    .map(PurchaseMapper::toDTO)
                    .toList();

            return new ResponseEntity<>(purchaseDTOs, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/products/{productId}/purchases")
    public ResponseEntity<String> addPurchaseToProduct(@PathVariable Long productId, @RequestBody Purchase purchase) {
        String result = purchaseService.addPurchaseToProduct(productId, purchase);

        if (result.startsWith("Error")) {
            return new ResponseEntity<>(result, HttpStatus.INTERNAL_SERVER_ERROR);
        } else if (result.contains("not found")) {
            return new ResponseEntity<>(result, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }
    @PutMapping("/products/{productId}/purchases/{purchaseId}")
    public ResponseEntity<String> updatePurchase(
            @PathVariable Long productId,
            @PathVariable Long purchaseId,
            @RequestBody Purchase updatedPurchase) {
        try {
            boolean updated = purchaseService.updatePurchase(productId, purchaseId, updatedPurchase);
            if (updated) {
                return ResponseEntity.ok("Purchase updated successfully.");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Purchase not found for the given product.");
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred while updating the purchase.");
        }
    }
    @DeleteMapping("/products/{productId}/purchases/{purchaseId}")
    public ResponseEntity<String> deletePurchase(
            @PathVariable Long productId,
            @PathVariable Long purchaseId) {

        try {
            boolean isDeleted = purchaseService.deletePurchase(productId, purchaseId);

            if (isDeleted) {
                return ResponseEntity.ok("Purchase deleted successfully.");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Purchase not found for the given product.");
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred while deleting the purchase.");
        }
    }




}
