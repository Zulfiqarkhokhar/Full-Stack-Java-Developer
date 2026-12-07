package com.example.ecomorderservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    private RestTemplate restTemplate;

    private RestClient restClient;

    public OrderService(RestTemplate restTemplate,RestClient restClient){
        this.restTemplate = restTemplate;
        this.restClient = restClient;
    }

    public String placeOrder(String productId) {
        // call inventory service to check inventory item
//        String response = restTemplate.getForObject("http://localhost:8081/inventory/"+productId, String.class);

        String response = restClient.get()
                .uri("http://localhost:8081/inventory/{productId}",productId)
                .retrieve()
                .body(String.class);

        return response.equals("In Stock")?"Order Placed":"Out of Stock";
    }
}
