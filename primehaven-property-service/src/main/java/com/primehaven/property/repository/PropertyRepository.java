package com.primehaven.property.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.primehaven.property.entity.Property;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {
    List<Property> findByFeaturedTrue();
    List<Property> findByLocationContainingIgnoreCase(String location);
    List<Property> findByPropertyTypeIgnoreCase(String propertyType);
}
