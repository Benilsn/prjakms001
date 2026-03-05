package dev.prj.aksms001.app.dto;

import java.math.BigDecimal;

public record CreateOrderRequest(
  String customerId,
  BigDecimal amount
) {}