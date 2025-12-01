package com.estate.property.entity;

import com.estate.property.enums.ListingType;
import com.estate.property.enums.PropertyStatus;
import com.estate.property.enums.PropertyType;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;
import java.util.List;

@SuperBuilder
@Getter
@Setter
@Document(collection = "Property")
@NoArgsConstructor
public class Property extends AbstractEntity {

    // Basic Information
    @Field("title")
    private String title;

    @Field("description")
    private String description;

    @Field("property_type")
    private PropertyType propertyType;

    @Field("listing_type")
    private ListingType listingType;

    @Field("status")
    private PropertyStatus status;

    @Field("amenities")
    private List<String> amenities;

    // Pricing
    @Field("price")
    private BigDecimal price;

    @Field("currency")
    private String currency;

    @Field("monthly_rent")
    private BigDecimal monthlyRent;

    @Field("security_deposit")
    private BigDecimal securityDeposit;

    @Field("maintenance_fee")
    private BigDecimal maintenanceFee;

    // Property Details
    @Field("bedrooms")
    private Integer bedrooms;

    @Field("bathrooms")
    private Integer bathrooms;

    @Field("balconies")
    private Integer balconies;

    @Field("floors")
    private Integer floors;

    @Field("floor_number")
    private Integer floorNumber;

    // Owner/Agent Information (Reference to User Service)
    @Field("owner_id")
    private String ownerId;

    @Field("agent_id")
    private String agentId;

    @Field("contact_phone")
    private String contactPhone;

    @Field("contact_email")
    private String contactEmail;

    @Field("is_owner_listing")
    private Boolean isOwnerListing;

    // Property Address
//    @DBRef // This creates a reference to PropertyAddress collection
    // Going with Embedded approach
    @Field("address")
    private PropertyAddress address;

    // Images
//    @DBRef // This creates a reference to PropertyImage collection
    @Field("images")
    private List<PropertyImage> images;

}
