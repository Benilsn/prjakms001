package dev.prj.aksms001.infra.config;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OrderListener {

  @KafkaListener(topics = "${app.kafka.topics.order-created}")
  public void onMessage(ConsumerRecord<String, String> record, Acknowledgment ack) {
    log.info("KAFKA MESSAGE RECEIVED topic={} partition={} offset={} key={} value={}",
      record.topic(), record.partition(), record.offset(), record.key(), record.value());

    if (ack != null) ack.acknowledge();
  }

}