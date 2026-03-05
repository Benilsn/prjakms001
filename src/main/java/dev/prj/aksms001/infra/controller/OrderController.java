package dev.prj.aksms001.infra.controller;

import dev.prj.aksms001.app.dto.CreateOrderRequest;
import dev.prj.aksms001.infra.service.OrderProducer;
import lombok.RequiredArgsConstructor;
import dev.prj.aksms001.domain.dto.OrderCreatedEvent;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.UUID;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

  private final OrderProducer producer;

  @PostMapping
  public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest request) {

    OrderCreatedEvent event = new OrderCreatedEvent(
      UUID.randomUUID().toString(),
      request.customerId(),
      request.amount(),
      Instant.now()
    );

    producer.publish(event);
    return ResponseEntity.noContent().build();
  }
}