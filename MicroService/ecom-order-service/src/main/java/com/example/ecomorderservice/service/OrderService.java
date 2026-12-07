package com.example.ecomorderservice.service;

import com.example.ecomorderservice.config.InventoryClient;
import com.example.ecomorderservice.dto.Inventory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    private RestTemplate restTemplate;

    private RestClient restClient;
    private InventoryClient inventoryClient;

    public OrderService(RestTemplate restTemplate,RestClient restClient,InventoryClient inventoryClient){
        this.restTemplate = restTemplate;
        this.restClient = restClient;
        this.inventoryClient = inventoryClient;
    }

    public String placeOrder(Long productId) {
        // call inventory service to check inventory item
//        String response = restTemplate.getForObject("http://localhost:8081/inventory/"+productId, String.class);

        Inventory inv = inventoryClient.getInventory(productId);
        int quantity = Math.toIntExact(inv.getQuantity());
        updateInvetory(inv);

        return quantity>=0?"Order placed":"Insufficient inventory";
    }

    private void updateInvetory(Inventory inv) {
        inv.setQuantity(inv.getQuantity()-1);
        restClient.post()
                .uri("http://localhost:8081/inventory/add")
                .body(inv)
                .retrieve()
                .toBodilessEntity();
    }
}
