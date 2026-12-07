package com.example.ecominventoryservice.service;

import com.example.ecominventoryservice.entity.Inventory;
import com.example.ecominventoryservice.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class InventoryService {

    private InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public Inventory checkInventory(Long productId) {
        Optional<Inventory> inventory = inventoryRepository.findById(productId);
        return inventory.get();
    }

    public void addInventory(Inventory inventory) {
        inventoryRepository.save(inventory);
    }
}
