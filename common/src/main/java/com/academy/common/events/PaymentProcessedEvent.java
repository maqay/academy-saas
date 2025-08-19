package com.academy.common.events;

import java.util.UUID;

public record PaymentProcessedEvent(UUID orderId, String status) {}
