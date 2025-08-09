package com.example.InventoryManagementSystem;

import com.example.InventoryManagementSystem.DataTransferObjects.ProductDTO;
import com.example.InventoryManagementSystem.DataTransferObjects.PurchaseDTO;
import com.example.InventoryManagementSystem.model.Product;
import com.example.InventoryManagementSystem.model.Purchase;

public class PurchaseMapper {

    public static PurchaseDTO toDTO(Purchase purchase) {
        if (purchase == null) return null;

        Product product = purchase.getProduct();

        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(product.getId());
        productDTO.setBrand(product.getBrand());
        productDTO.setModel(product.getModel());
        productDTO.setCategory(product.getCategory());
        productDTO.setUnitPrice(product.getUnitPrice());
        productDTO.setStock(product.getStock());

        PurchaseDTO dto = new PurchaseDTO();
        dto.setPurchaseID(purchase.getPurchaseId());
        dto.setDate(purchase.getDate());
        dto.setQuantity(purchase.getQuantity());
        dto.setUnitCost(purchase.getUnitCost());
        dto.setTotalCost(purchase.getTotalCost());
        dto.setSupplier(purchase.getSupplier());
        dto.setBrandName(productDTO.getBrand());
        dto.setModelName(productDTO.getModel());

        return dto;
    }
}
