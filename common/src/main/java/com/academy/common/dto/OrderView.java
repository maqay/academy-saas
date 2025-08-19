package com.academy.common.dto;

import java.util.UUID;
import java.math.BigDecimal;

public record OrderView(UUID id, UUID userId, UUID courseId, BigDecimal amount, String status, String idempotencyKey) {}
