package com.estate.property.requests;

import com.estate.property.enums.ListingType;
import com.estate.property.enums.PropertyStatus;
import com.estate.property.enums.PropertyType;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PropertyCreateRequest(
        @NotBlank(message = "Title is required")
        @Size(min = 3, max = 200, message = "Title must be between 3 and 200 characters")
        String title,

        @NotBlank(message = "Description is required")
        @Size(min = 10, max = 5000, message = "Description must be between 10 and 5000 characters")
        String description,

        @NotNull(message = "Property type is required")
        PropertyType propertyType,

        @NotNull(message = "Listing type is required")
        ListingType listingType,

        PropertyStatus status,

        List<String> amenities,

        // Pricing
        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
        BigDecimal price,

        @NotBlank(message = "Currency is required")
        String currency,

        BigDecimal monthlyRent,
        BigDecimal securityDeposit,
        BigDecimal maintenanceFee,

        // Property Details
        @Min(value = 0, message = "Bedrooms cannot be negative")
        Integer bedrooms,

        @Min(value = 0, message = "Bathrooms cannot be negative")
        Integer bathrooms,

        @Min(value = 0, message = "Balconies cannot be negative")
        Integer balconies,

        @Min(value = 0, message = "Floors cannot be negative")
        Integer floors,

        @Min(value = 0, message = "Floor number cannot be negative")
        Integer floorNumber,

        // Owner/Agent Information
        String ownerId,
        String agentId,

        @Pattern(regexp = "^(?:\\+91|91|0)?[6-9]\\d{9}$",
                message = "Invalid Indian phone number. Must be 10 digits starting with 6-9")
        String contactPhone,

        @Email(message = "Invalid email address")
        String contactEmail,

        Boolean isOwnerListing,

        // Address Fields (embedded directly)
        @NotBlank(message = "Street is required")
        String street,

        @NotBlank(message = "Locality is required")
        String locality,

        String landmark,

        @NotBlank(message = "City is required")
        String city,

        @NotBlank(message = "State is required")
        String state,

        @NotBlank(message = "Country is required")
        String country,

        @NotBlank(message = "Zip code is required")
        @Pattern(regexp = "^[1-9][0-9]{5}$",
                message = "Invalid Indian PIN code. Must be 6 digits and cannot start with 0")
        String zipCode,

        String fullAddress,

        // Images (can be null initially, added via separate upload endpoint)
        @Size(max = 20, message = "Maximum 20 images allowed")
        @Valid
        List<PropertyImageRequest> images
) {
        public PropertyCreateRequest {
                if (ListingType.RENT == listingType && monthlyRent == null)
                        throw new IllegalArgumentException("Monthly rent is required for rental properties");

                if (amenities == null) amenities = List.of();
                if (images == null) images = List.of();
                if (currency == null) currency = "INR";

                if (fullAddress == null || fullAddress.isBlank()) {
                        fullAddress = String.format("%s, %s, %s, %s %s",
                                street, locality, city, state, zipCode);
                }
        }
}
