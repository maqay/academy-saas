package com.academy.common.dto;

import java.math.BigDecimal;

public record CreateCourseRequest(String title, BigDecimal price, String assetUrl) {}
