package com.estate.property.controller;

import com.estate.property.requests.PropertyCreateRequest;
import com.estate.property.requests.PropertyFetchRequest;
import com.estate.property.requests.PropertyImageRequest;
import com.estate.property.requests.PropertyUpdateRequest;
import com.estate.property.response.PropertyResponse;
import com.estate.property.service.PropertyService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/property")
public class PropertyController extends AbstractController {

    private final PropertyService propertyService;

    @PostMapping("/publish")
    public ResponseEntity<?> publishProperty(@Valid @RequestBody PropertyCreateRequest propertyCreateRequest)
            throws Exception {
        return generateResponse(propertyService.publishProperty(propertyCreateRequest), HttpStatus.CREATED);
    }

    @GetMapping("/list")
    public ResponseEntity<?> getAllProperties(@RequestParam(defaultValue = "2", required = false) int limit,
                                              @RequestParam(defaultValue = "0", required = false) int offset,
                                              final HttpServletResponse response)
            throws Exception {
        List<PropertyResponse> allProperties = propertyService.getAllProperties(limit, offset);
        updateResponseHeaders(response, Map.of(
                "count", CollectionUtils.isEmpty(allProperties) ? "0" : String.valueOf(allProperties.size())
                )
        );
        return generateResponse(allProperties, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getPropertyByFilters(final @RequestBody PropertyFetchRequest fetchRequest,
                                                  final HttpServletResponse response) throws Exception {
        List<PropertyResponse> propertyResponses = propertyService.getPropertiesByFilters(fetchRequest);
        updateResponseHeaders(response, Map.of(
                        "count", CollectionUtils.isEmpty(propertyResponses) ? "0" : String.valueOf(propertyResponses.size())
                )
        );
        return generateResponse(propertyResponses, HttpStatus.OK);
    }

    @PostMapping("/images/upload")
    public ResponseEntity<?> uploadImages(final @Valid PropertyImageRequest imageRequest) throws Exception {
        return generateResponse(propertyService.uploadImage(imageRequest), HttpStatus.CREATED);
    }

    @PatchMapping("/update")
    public ResponseEntity<?> updatePropertyDetails(final @RequestParam String id,
                                                   final @RequestBody PropertyUpdateRequest updateRequest)
            throws Exception {
        return generateResponse(propertyService.updateProperty(id, updateRequest), HttpStatus.OK);
    }

    @DeleteMapping("/de-list")
    public ResponseEntity<?> deListProperty(final @RequestParam String id) throws Exception {
        return generateResponse(propertyService.deListProperty(id), HttpStatus.NO_CONTENT);
    }

}
