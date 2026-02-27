package dev.prj.aksms001.infra.config;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.TopicPartition;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.util.backoff.FixedBackOff;

@Slf4j
@Configuration
public class KafkaErrorHandlerConfig {

  @Bean
  public DefaultErrorHandler handleError(
    KafkaTemplate<Object, Object> template,
    @Value("${app.kafka.topics.order-created-dlq}") String dlqTopic
  ) {
    DeadLetterPublishingRecoverer recoverer = new DeadLetterPublishingRecoverer(
      template,
      (record, ex) -> new TopicPartition(dlqTopic, record.partition())
    );

    DefaultErrorHandler handler = new DefaultErrorHandler(recoverer, new FixedBackOff(2000L, 3));
    handler.setRetryListeners((record, ex, deliveryAttempt) -> {
      log.error("Retry attempt {} for {} - {}@{}", deliveryAttempt, record.topic(), record.partition(), record.offset());
    });

    handler.addNotRetryableExceptions(IllegalArgumentException.class);
    return handler;
  }
}