package dev.prj.aksms001.domain.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderCreatedEvent(
  String orderId,
  String customerId,
  BigDecimal amount,
  Instant createdAt
) {}