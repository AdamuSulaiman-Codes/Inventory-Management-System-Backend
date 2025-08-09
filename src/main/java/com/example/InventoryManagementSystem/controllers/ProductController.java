package com.example.InventoryManagementSystem.controllers;

import com.example.InventoryManagementSystem.DataTransferObjects.ProductDTO;
import com.example.InventoryManagementSystem.ProductMapper;
import com.example.InventoryManagementSystem.model.Product;
import com.example.InventoryManagementSystem.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRange;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<ProductDTO>> getAllProducts(){
        List<Product> products = productService.getAllProducts();
        List<ProductDTO> productDTOS = products.stream().map(ProductMapper::toDTO).toList();

        return new ResponseEntity<>(productDTOS, HttpStatus.OK);
    }

    @PostMapping("/products")
    public ResponseEntity<String> addProduct(@RequestBody Product product){
        productService.addNewProduct(product);
        return new ResponseEntity<>("Added",HttpStatus.CREATED);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return new ResponseEntity<>("Deleted", HttpStatus.OK);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable Long id, @RequestBody Product product){
        productService.updateProduct(id, product);

        return  new ResponseEntity<>("Updated", HttpStatus.OK);
    }

    @GetMapping("/load")
    public String load(){
        productService.loadData();
        return "loaded";
    }
}
