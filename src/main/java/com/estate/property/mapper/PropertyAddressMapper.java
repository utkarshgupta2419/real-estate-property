package com.estate.property.mapper;

import com.estate.property.entity.PropertyAddress;
import com.estate.property.requests.PropertyCreateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PropertyAddressMapper {

//    @Mapping(target = "createdDate", ignore = true)
//    @Mapping(target = "updatedDate", ignore = true)
    @Mapping(target = "street", source = "street")
    @Mapping(target = "locality", source = "locality")
    @Mapping(target = "landmark", source = "landmark")
    @Mapping(target = "city", source = "city")
    @Mapping(target = "state", source = "state")
    @Mapping(target = "country", source = "country")
    @Mapping(target = "zipCode", source = "zipCode")
    @Mapping(target = "fullAddress", source = "fullAddress")
    PropertyAddress toPropertyAddress(PropertyCreateRequest request);

}
