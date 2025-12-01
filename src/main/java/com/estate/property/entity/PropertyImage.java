package com.estate.property.entity;

import com.estate.property.enums.ImageType;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Field;


@Getter
@Setter
public class PropertyImage {

    @Field("image_url")
    private String imageUrl;           // Cloudinary CDN URL

    @Field("public_id")
    private String publicId;           // Cloudinary public_id

    @Field("caption")
    private String caption;

    @Field("type")
    private ImageType type;

}
