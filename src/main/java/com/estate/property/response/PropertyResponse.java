package com.estate.property.response;

import com.estate.property.enums.ImageType;
import com.estate.property.enums.ListingType;
import com.estate.property.enums.PropertyStatus;
import com.estate.property.enums.PropertyType;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PropertyResponse(

        String id,
        String title,
        String description,
        PropertyType propertyType,
        ListingType listingType,
        PropertyStatus status,
        List<String> amenities,

        // Pricing
        BigDecimal price,
        String currency,
        BigDecimal monthlyRent,
        BigDecimal securityDeposit,
        BigDecimal maintenanceFee,

        // Property Details
        Integer bedrooms,
        Integer bathrooms,
        Integer balconies,
        Integer floors,
        Integer floorNumber,

        // Owner/Agent Information
        String ownerId,
        String agentId,
        String contactPhone,
        String contactEmail,
        Boolean isOwnerListing,

        // Embedded Address
        AddressInfo address,

        // Embedded Images
        List<ImageInfo> images,

        // Metadata
        LocalDateTime createdDate,
        LocalDateTime updatedDate,
        Integer viewCount,
        Integer favoriteCount
) {
    // Nested record for Address
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record AddressInfo(
            String street,
            String locality,
            String landmark,
            String city,
            String state,
            String country,
            String zipCode,
            String fullAddress,
            Double latitude,
            Double longitude
    ) {}

    // Nested record for Image
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record ImageInfo(
            String imageUrl,
            String publicId,
            String caption,
            ImageType type
    ) {}
}
