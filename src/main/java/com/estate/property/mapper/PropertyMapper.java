package com.estate.property.mapper;

import com.estate.property.entity.Property;
import com.estate.property.requests.PropertyCreateRequest;
import com.estate.property.response.PropertyResponse;
import org.bson.types.ObjectId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(
        componentModel = "spring",
        uses = {PropertyAddressMapper.class, PropertyImageMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface PropertyMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "address", source = ".") // use the entire source (as address is in flatten fields
    @Mapping(target = "images", source = "images")
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "updatedDate", ignore = true)
    Property toProperty(final PropertyCreateRequest request);

    @Mapping(source = "id", target = "id", qualifiedByName = "objectIdToString" )
    @Mapping(source = "createdDate", target = "createdDate")
    @Mapping(source = "updatedDate", target = "updatedDate")
    @Mapping(source = "address", target = "address")
    @Mapping(source = "images", target = "images")
    PropertyResponse toPropertyResponse(final Property property);

    List<PropertyResponse> toPropertyResponseList(final List<Property> properties);

    @Named("objectIdToString")
    default String objectIdToString(final ObjectId objectId) {
        return objectId != null ? objectId.toHexString() : null;
    }

}
