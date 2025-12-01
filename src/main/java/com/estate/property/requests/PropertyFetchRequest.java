package com.estate.property.requests;

import com.estate.property.enums.ListingType;
import com.estate.property.enums.PropertyType;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PropertyFetchRequest(
        String title,
        PropertyType propertyType,
        ListingType listingType,

        // Numeric filters
        BigDecimal minPrice,
        BigDecimal maxPrice,

        // Detail filters
        Integer bedrooms,
        Integer bathrooms,

        // Location filter
        String city,

        Integer page,
        Integer size
) {
    public PropertyFetchRequest {
        if (page == null) page = 0;
        if (size == null) size = 2;
    }
}
