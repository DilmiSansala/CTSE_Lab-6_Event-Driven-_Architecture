package com.example.billing_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BillingConsumer {
  @KafkaListener(topics = "order-topic", groupId = "billing-group")
  public void consume(String msg) {
    System.out.println("Billing received: " + msg);
  }
}