package com.estate.property.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;

@SuperBuilder
@NoArgsConstructor
@Getter
public abstract class AbstractEntity {

    @Id
    @Field("_id")
    private ObjectId id;

    @CreatedDate // Use @EnableMongoAuditing
    @Field("created_date")
    private LocalDateTime createdDate;

    @LastModifiedDate // Use @EnableMongoAuditing
    @Field("updated_date")
    private LocalDateTime updatedDate;

}
