package com.primehaven.property.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.primehaven.property.entity.Property;
import com.primehaven.property.repository.PropertyRepository;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;

    public PropertyService(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    public Optional<Property> getPropertyById(Long id) {
        return propertyRepository.findById(id);
    }

    public List<Property> getFeaturedProperties() {
        return propertyRepository.findByFeaturedTrue();
    }

    public Property createProperty(Property property) {
        return propertyRepository.save(property);
    }

    public Optional<Property> updateProperty(Long id, Property updatedProperty) {
        return propertyRepository.findById(id).map(existing -> {
            existing.setTitle(updatedProperty.getTitle());
            existing.setDescription(updatedProperty.getDescription());
            existing.setPrice(updatedProperty.getPrice());
            existing.setLocation(updatedProperty.getLocation());
            existing.setPropertyType(updatedProperty.getPropertyType());
            existing.setBedrooms(updatedProperty.getBedrooms());
            existing.setBathrooms(updatedProperty.getBathrooms());
            existing.setAreaSqFt(updatedProperty.getAreaSqFt());
            existing.setFeatured(updatedProperty.getFeatured());
            return propertyRepository.save(existing);
        });
    }

    public boolean deleteProperty(Long id) {
        if (propertyRepository.existsById(id)) {
            propertyRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
