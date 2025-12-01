package com.estate.property.service;

import com.estate.property.entity.Property;
import com.estate.property.mapper.PropertyMapper;
import com.estate.property.repository.PropertyDao;
import com.estate.property.repository.PropertyRepository;
import com.estate.property.requests.PropertyCreateRequest;
import com.estate.property.requests.PropertyFetchRequest;
import com.estate.property.requests.PropertyImageRequest;
import com.estate.property.requests.PropertyUpdateRequest;
import com.estate.property.response.PropertyResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PropertyService {

    private final PropertyDao propertyDao;
    private final PropertyMapper propertyMapper;
    private final PropertyRepository propertyRepository;

    public PropertyResponse publishProperty(final PropertyCreateRequest propertyCreateRequest) throws Exception {
        Property property = propertyMapper.toProperty(propertyCreateRequest);
        Property savedProperty = propertyDao.saveProperty(property);
        return propertyMapper.toPropertyResponse(savedProperty);
    }

    public List<PropertyResponse> getAllProperties(final int limit, final int offset) throws Exception {
        Pageable pageRequest = PageRequest.of(offset, limit, Sort.by("createdDate"));
        Page<Property> properties = propertyDao.fetchAllProperties(pageRequest);
        return propertyMapper.toPropertyResponseList(properties.toList());
    }

    public List<PropertyResponse> getPropertiesByFilters(final PropertyFetchRequest fetchRequest) {
        List<Property> properties = propertyDao.fetchFilteredProperties(fetchRequest);
        return propertyMapper.toPropertyResponseList(properties);
    }

    public String uploadImage(final PropertyImageRequest imageRequest) throws Exception {
        //TODO: PENDING IMPL
        return "";
    }

    public PropertyResponse updateProperty(final String id, final PropertyUpdateRequest updateRequest) throws Exception {
        final Property updatedProperty = propertyDao.updatePropertyDetails(id, updateRequest);
        return propertyMapper.toPropertyResponse(updatedProperty);
    }

    public String deListProperty(final String id) {
        propertyDao.deListProperty(id);
        return "Property de-listed successfully.";
    }
}
