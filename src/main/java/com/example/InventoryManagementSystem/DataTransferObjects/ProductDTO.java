package com.example.InventoryManagementSystem.DataTransferObjects;

import lombok.Data;

import java.util.List;

@Data
public class ProductDTO {
    private Long id;
    private String brand;
    private String model;
    private String category;
    private double unitPrice;
    private int stock;
    private List<PurchaseDTO> purchases;
    private List<SaleDTO> sales;
}
