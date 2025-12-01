package com.estate.property.requests;

import com.estate.property.enums.ImageType;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record PropertyImageRequest(
        @NotBlank(message = "Image URL is required")
        String imageUrl,

        @NotBlank(message = "Public ID is required")
        String publicId,

        String caption,

        ImageType type
) {
        public PropertyImageRequest {
                if (type == null) type = ImageType.INTERIOR;
        }
}
