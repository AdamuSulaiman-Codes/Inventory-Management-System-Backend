package com.example.InventoryManagementSystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Purchase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long purchaseId;
    private Date date;
    private int quantity;
    private double unitCost;
    private double totalCost;
    private String supplier;
    private String modelName;
    private String brandName;
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

}
