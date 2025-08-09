package com.example.InventoryManagementSystem;

import com.example.InventoryManagementSystem.DataTransferObjects.ProductDTO;
import com.example.InventoryManagementSystem.DataTransferObjects.SaleDTO;
import com.example.InventoryManagementSystem.model.Product;
import com.example.InventoryManagementSystem.model.Sale;

public class SaleMapper {
    public static SaleDTO toDTO(Sale sale){
        Product product = sale.getProduct();

        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(product.getId());
        productDTO.setBrand(product.getBrand());
        productDTO.setModel(product.getModel());
        productDTO.setCategory(product.getCategory());
        productDTO.setUnitPrice(product.getUnitPrice());
        productDTO.setStock(product.getStock());

        SaleDTO saleDTO = new SaleDTO();

        saleDTO.setSaleID(sale.getSaleId());
        saleDTO.setQuantity(sale.getQuantity());
        saleDTO.setDate(sale.getDate());
        saleDTO.setCustomerName(sale.getCustomerName());
        saleDTO.setEmail(sale.getEmail());
        saleDTO.setPrice(sale.getPrice());
        saleDTO.setBrandName(product.getBrand());
        saleDTO.setModelName(product.getModel());

        return  saleDTO;
    }
}
