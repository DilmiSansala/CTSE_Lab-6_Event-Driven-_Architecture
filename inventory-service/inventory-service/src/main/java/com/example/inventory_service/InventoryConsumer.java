package com.example.inventory_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryConsumer {
  @KafkaListener(topics = "order-topic", groupId = "inventory-group")
  public void consume(String msg) {
    System.out.println("Inventory received: " + msg);
  }
}