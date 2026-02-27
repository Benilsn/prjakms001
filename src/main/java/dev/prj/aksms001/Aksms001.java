package dev.prj.aksms001;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class Aksms001 {

  public static void main(String[] args) {
    SpringApplication.run(Aksms001.class, args);
  }

}
