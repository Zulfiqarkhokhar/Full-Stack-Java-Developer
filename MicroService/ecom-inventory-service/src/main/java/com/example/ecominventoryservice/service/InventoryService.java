package com.example.ecominventoryservice.service;

import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    public String checkInventory(String productId) {
        System.out.println("Checking inventory for product ID: " + productId);
        return productId.equals("1")? "In Stock" : "Out of Stock";
    }
}
