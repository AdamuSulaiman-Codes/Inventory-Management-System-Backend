package com.example.InventoryManagementSystem;

import com.example.InventoryManagementSystem.DataTransferObjects.ProductDTO;
import com.example.InventoryManagementSystem.DataTransferObjects.PurchaseDTO;
import com.example.InventoryManagementSystem.DataTransferObjects.SaleDTO;
import com.example.InventoryManagementSystem.model.Product;

import java.util.List;

public class ProductMapper {
    public static ProductDTO toDTO(Product product){
        ProductDTO dto = new ProductDTO();
        //store the product values
        dto.setId(product.getId());
        dto.setBrand(product.getBrand());
        dto.setModel(product.getModel());
        dto.setCategory(product.getCategory());
        dto.setUnitPrice(product.getUnitPrice());
        dto.setStock(product.getStock());

        List<PurchaseDTO> purchaseDTOS = product.getPurchases().stream().map(purchase -> {
            PurchaseDTO purchaseDTO = new PurchaseDTO();
            purchaseDTO.setPurchaseID(purchase.getPurchaseId());
            purchaseDTO.setDate(purchase.getDate());
            purchaseDTO.setQuantity(purchase.getQuantity());
            purchaseDTO.setUnitCost(purchase.getUnitCost());
            purchaseDTO.setTotalCost(purchase.getTotalCost());
            purchaseDTO.setSupplier(purchase.getSupplier());
            purchaseDTO.setBrandName(product.getBrand());
            purchaseDTO.setModelName(product.getModel());
            return purchaseDTO;
        }).toList();

        List<SaleDTO> saleDTOS = product.getSales().stream().map(sale -> {
            SaleDTO sdto = new SaleDTO();
            sdto.setSaleID(sale.getSaleId());
            sdto.setDate(sale.getDate());
            sdto.setQuantity(sale.getQuantity());
            sdto.setPrice(sale.getPrice());
            sdto.setCustomerName(sale.getCustomerName());
            sdto.setEmail(sale.getEmail());
            sdto.setBrandName(product.getBrand());
            sdto.setModelName(product.getModel());
            return sdto;
        }).toList();

        dto.setPurchases(purchaseDTOS);
        dto.setSales(saleDTOS);

        return dto;
    }
}
