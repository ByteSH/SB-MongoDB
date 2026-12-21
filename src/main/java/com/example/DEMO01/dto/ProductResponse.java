package com.example.DEMO01.dto;

import java.math.BigDecimal;

public record ProductResponse(

        String id,
        String name,
        BigDecimal price,
        Integer quantity
) {}
