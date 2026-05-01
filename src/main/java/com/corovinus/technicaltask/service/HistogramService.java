package com.corovinus.technicaltask.service;

import com.corovinus.technicaltask.domain.Hotel;
import com.corovinus.technicaltask.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class HistogramService {

    private final HotelRepository hotelRepository;

    @Transactional(readOnly = true)
    public Map<String, Long> getHistogram(String param) {
        Stream<String> values = switch (param) {
            case "brand" -> hotelRepository.findAll().stream().map(Hotel::getBrand);
            case "city" -> hotelRepository.findAll().stream().map(hotel -> hotel.getAddress().getCity());
            case "country" -> hotelRepository.findAll().stream().map(hotel -> hotel.getAddress().getCountry());
            case "amenities" -> hotelRepository.findAll().stream().flatMap(hotel -> hotel.getAmenities().stream());
            default -> throw new IllegalArgumentException("Unsupported histogram parameter: " + param);
        };

        return values.collect(Collectors.groupingBy(
                Function.identity(),
                LinkedHashMap::new,
                Collectors.counting()
        ));
    }

}
