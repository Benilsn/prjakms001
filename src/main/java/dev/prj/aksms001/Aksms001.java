package dev.prj.aksms001;

import org.apache.kafka.clients.producer.*;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;

public class Aksms001 {

  public static void main(String[] args) {
    String bootstrap = System.getenv().getOrDefault("KAFKA_BOOTSTRAP", "localhost:9092");
    String topic = System.getenv().getOrDefault("KAFKA_TOPIC", "test2");
    String message = args.length > 0 ? String.join(" ", args) : "hello from java";

    Properties props = new Properties();
    props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrap);
    props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
    props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
    props.put(ProducerConfig.ACKS_CONFIG, "all");

    try (KafkaProducer<String, String> producer = new KafkaProducer<>(props)) {
      ProducerRecord<String, String> record = new ProducerRecord<>(topic, null, message);

      producer.send(record, (metadata, exception) -> {
        if (exception != null) {
          System.err.println("Failed to publish: " + exception.getMessage());
          exception.printStackTrace();
          return;
        }
        System.out.printf(
          "Published to topic=%s partition=%d offset=%d%n",
          metadata.topic(), metadata.partition(), metadata.offset()
        );
      });

      producer.flush();
    }
  }

}
