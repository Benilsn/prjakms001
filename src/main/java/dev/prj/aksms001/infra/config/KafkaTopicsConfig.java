package dev.prj.aksms001.infra.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicsConfig {

  @Bean
  NewTopic orderCreatedTopic(@Value("${app.kafka.topics.order-created}") String name) {
    return new NewTopic(name, 1, (short) 1);
  }

  @Bean
  NewTopic orderCreatedDlqTopic(@Value("${app.kafka.topics.order-created-dlq}") String name) {
    return new NewTopic(name, 1, (short) 1);
  }
}