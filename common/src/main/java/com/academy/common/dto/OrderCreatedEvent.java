package com.academy.common.events;

import java.util.UUID;
import java.math.BigDecimal;

public record OrderCreatedEvent(UUID orderId, UUID userId, UUID courseId, BigDecimal amount, String idempotencyKey) {}
