package com.academy.common.dto;

import java.util.UUID;

public record CreateOrderRequest(UUID courseId, String idempotencyKey) {}
