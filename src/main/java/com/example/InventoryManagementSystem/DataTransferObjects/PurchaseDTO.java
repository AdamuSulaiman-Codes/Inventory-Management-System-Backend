package com.example.InventoryManagementSystem.DataTransferObjects;

import lombok.Data;

import java.util.Date;

@Data
public class PurchaseDTO {
    private Long purchaseID;
    private Date date;
    private int quantity;
    private double unitCost;
    private double totalCost;
    private String supplier;
    private String brandName;
    private String modelName;
}
