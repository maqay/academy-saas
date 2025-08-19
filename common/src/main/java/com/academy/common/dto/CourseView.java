package com.academy.common.dto;

import java.util.UUID;
import java.math.BigDecimal;

public record CourseView(UUID id, String title, BigDecimal price, String status, UUID instructorId, String assetUrl) {}
