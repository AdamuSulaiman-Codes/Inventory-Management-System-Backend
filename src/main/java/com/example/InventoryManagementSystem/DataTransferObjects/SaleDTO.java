package com.example.InventoryManagementSystem.DataTransferObjects;

import lombok.Data;

import java.util.Date;

@Data
public class SaleDTO {
    private Long saleID;
    private Date date;
    private int quantity;
    private double price;
    private String customerName;
    private String email;
    private String brandName;
    private String modelName;
}
