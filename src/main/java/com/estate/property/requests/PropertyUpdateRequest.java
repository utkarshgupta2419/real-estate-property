package com.estate.property.requests;

import com.estate.property.enums.PropertyStatus;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PropertyUpdateRequest(
        String title,
        String description,
        PropertyStatus status,
        List<String> amenities,
        BigDecimal price,
        BigDecimal securityDeposit,
        BigDecimal maintenanceFee
) {
}
