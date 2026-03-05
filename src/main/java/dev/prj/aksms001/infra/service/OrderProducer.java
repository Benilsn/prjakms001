package dev.prj.aksms001.infra.service;

import dev.prj.aksms001.domain.dto.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderProducer {

  @Value("${app.kafka.topics.order-created}")
  private String topic;

  private final KafkaTemplate<String, Object> kafkaTemplate;

  public void publish(OrderCreatedEvent event) {
    kafkaTemplate.send(topic, event.orderId(), event);
  }
}