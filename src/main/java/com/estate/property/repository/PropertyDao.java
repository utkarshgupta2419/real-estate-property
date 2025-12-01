package com.estate.property.repository;

import com.estate.property.entity.Property;
import com.estate.property.requests.PropertyFetchRequest;
import com.estate.property.requests.PropertyUpdateRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
@Slf4j
public class PropertyDao {

    private final PropertyRepository propertyRepository;
    private final MongoTemplate mongoTemplate;

    public Property saveProperty(final Property property) {
        return propertyRepository.save(property);
    }

    public Page<Property> fetchAllProperties(final Pageable pageRequest) {
        return propertyRepository.findAll(pageRequest);
    }

    public List<Property> fetchFilteredProperties(final PropertyFetchRequest fetchRequest) {
        Pageable pageable = PageRequest.of(
                fetchRequest.page(),
                fetchRequest.size()
        );
        final Query query = new Query() {{
            with(pageable);
        }};
        final List<Criteria> criterias = new ArrayList<>();
        Optional.ofNullable(fetchRequest.title()).filter(s -> !s.isBlank())
                .ifPresent(criteria -> {
                    // 'i' makes the search case-insensitive, regex works like 'LIKE'
                    criterias.add(Criteria.where("title").regex(criteria, "i"));
                });

        Optional.ofNullable(fetchRequest.propertyType())
                .ifPresent(criteria -> criterias.add(Criteria.where("property_type").is(criteria)));

        Optional.ofNullable(fetchRequest.listingType())
                .ifPresent(criteria -> criterias.add(Criteria.where("listing_type").is(criteria)));

        Optional.ofNullable(fetchRequest.bedrooms())
                .ifPresent(criteria -> criterias.add(Criteria.where("bedrooms").is(criteria)));

        Optional.ofNullable(fetchRequest.bathrooms())
                .ifPresent(criteria -> criterias.add(Criteria.where("bathrooms").is(criteria)));

        if (Objects.nonNull(fetchRequest.minPrice()) || Objects.nonNull(fetchRequest.maxPrice())) {
            Criteria priceCriteria = Criteria.where("price");
            if (fetchRequest.minPrice() != null)
                priceCriteria.gte(fetchRequest.minPrice());
            if (fetchRequest.maxPrice() != null)
                priceCriteria.lte(fetchRequest.maxPrice());
            criterias.add(priceCriteria);
        }

        Optional.ofNullable(fetchRequest.city())
                .filter(s -> !s.isBlank())
                // dot notation for embedded fields: "address.city"
                .ifPresent(criteria -> criterias.add(Criteria.where("address.city").is(criteria)));

        if (!criterias.isEmpty())
            query.addCriteria(new Criteria().andOperator(criterias));

        return mongoTemplate.find(query, Property.class);
    }

    public void deListProperty(final String id) {
        ObjectId objectId = new ObjectId(id);
        propertyRepository.deleteById(objectId);
    }

    public Property updatePropertyDetails(final String id, final PropertyUpdateRequest updateRequest) {
        Query query = new Query(Criteria.where("_id").is(new ObjectId(id)));
        Update update = new Update();
        Optional.ofNullable(updateRequest.amenities())
                        .ifPresent(amenities -> update.set("amenities", amenities));
        Optional.ofNullable(updateRequest.description())
                .ifPresent(desc -> update.set("description", desc) );
        Optional.ofNullable(updateRequest.title())
                .ifPresent(title -> update.set("title", title));
        Optional.ofNullable(updateRequest.maintenanceFee())
                .ifPresent(m -> update.set("maintenance_fee", m));
        Optional.ofNullable(updateRequest.price())
                .ifPresent(p -> update.set("price", p));
        Optional.ofNullable(updateRequest.securityDeposit())
                .ifPresent(s -> update.set("security_deposit", s));
        Optional.ofNullable(updateRequest.status())
                .ifPresent(status -> update.set("status", status));
        if (update.getUpdateObject().isEmpty())
            return propertyRepository.findById(new ObjectId(id)).orElse(Property.builder().build());

        return mongoTemplate.findAndModify(
                query,
                update,
                new FindAndModifyOptions().returnNew(true), // Crucial: Ensures the method returns the updated document, not the original one
                Property.class
        );
    }
}
