package com.estate.property.repository;

import com.estate.property.entity.Property;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PropertyRepository extends MongoRepository<Property, ObjectId> {

    Page<Property> findAll(final Pageable pageable);
}
