package com.example.ecominventoryservice.controller;

import com.example.ecominventoryservice.entity.Inventory;
import com.example.ecominventoryservice.service.InventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{productId}")
    public Inventory checkInventory(@PathVariable Long productId) {
        return inventoryService.checkInventory(productId);
    }

    @PostMapping("/add")
    public String addInventory(@RequestBody Inventory inventory) {
        inventoryService.addInventory(inventory);
        return "Inventory added successfully";
    }
}
