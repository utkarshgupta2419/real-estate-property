package com.estate.property.mapper;

import com.estate.property.entity.PropertyImage;
import com.estate.property.requests.PropertyImageRequest;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PropertyImageMapper {

    PropertyImage toPropertyImage(PropertyImageRequest request);

    List<PropertyImage> toPropertyImageList(List<PropertyImageRequest> requests);

}
