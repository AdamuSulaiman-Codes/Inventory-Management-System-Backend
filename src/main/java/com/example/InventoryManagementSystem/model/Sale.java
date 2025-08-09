package com.example.InventoryManagementSystem.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long saleId;
    private Date date;
    private int quantity;
    private double price;
    private String customerName;
    private String email;
    private String modelName;
    private String brandName;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
}
