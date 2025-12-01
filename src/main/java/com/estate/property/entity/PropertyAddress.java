package com.estate.property.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Field;

@Getter
@Setter
public class PropertyAddress {

    @Field("street")
    private String street;

    @Field("locality")
    private String locality;

    @Field("landmark")
    private String landmark;

    @Field("city")
    private String city;

    @Field("state")
    private String state;

    @Field("country")
    private String country;

    @Field("zip_code")
    private String zipCode;

    @Field("full_address")
    private String fullAddress;

}
