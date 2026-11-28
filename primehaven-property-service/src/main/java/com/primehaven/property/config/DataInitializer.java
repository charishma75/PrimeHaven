package com.primehaven.property.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.primehaven.property.entity.Property;
import com.primehaven.property.repository.PropertyRepository;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initProperties(PropertyRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                List<Property> luxuryList = List.of(
                    new Property("The Beverly Hills Grand Manor",
                        "Palatial French Chateau estate featuring private tennis court, infinity pool, wine cellar, and panoramic canyon views.",
                        18500000.0, "Beverly Hills, CA", "Mansion", 7, 9, 11500.0, true),
                    new Property("Manhattan Skyline Penthouse",
                        "Ultra-luxurious duplex penthouse overlooking Central Park with 360-degree skyline views, private elevator, and rooftop terrace.",
                        12750000.0, "Tribeca, New York, NY", "Penthouse", 4, 5, 6200.0, true),
                    new Property("Oceanfront Modern Villa",
                        "Contemporary architectural masterpiece directly on Miami Beach with private dock, floor-to-ceiling glass, and smart home automation.",
                        9400000.0, "Miami Beach, FL", "Villa", 5, 6, 7800.0, true),
                    new Property("Aspen Alpine Luxury Chalet",
                        "Premier ski-in/ski-out mountain sanctuary with timber cathedral ceilings, heated outdoor spa, and heated driveway.",
                        14200000.0, "Aspen, CO", "Chalet", 6, 7, 8900.0, false),
                    new Property("Malibu Pacific Cliffside Estate",
                        "Dramatic cliffside retreat with private beach stairs, infinity-edge pool hovering over the Pacific Ocean, and state-of-the-art cinema.",
                        22000000.0, "Malibu, CA", "Estate", 6, 8, 10400.0, true),
                    new Property("Palm Jumeirah Signature Water Villa",
                        "Exclusive beachfront residence with bespoke Italian furnishings, private infinity pool, and direct access to tranquil lagoon waters.",
                        16800000.0, "Palm Jumeirah, Dubai", "Villa", 5, 6, 9200.0, true)
                );
                repository.saveAll(luxuryList);
                System.out.println("Seeded " + luxuryList.size() + " luxury real estate records.");
            }
        };
    }
}
