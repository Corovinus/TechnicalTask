package com.corovinus.technicaltask.service;

import com.corovinus.technicaltask.domain.Hotel;
import com.corovinus.technicaltask.dto.response.HotelShortResponse;
import com.corovinus.technicaltask.mapper.HotelMapper;
import com.corovinus.technicaltask.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    @Transactional(readOnly = true)
    public List<HotelShortResponse> search(String name, String brand, String city, String country, Set<String> amenities) {

        return hotelRepository.findAll()
                .stream()
                .filter(hotel -> containsIgnoreCase(hotel.getName(), name))
                .filter(hotel -> containsIgnoreCase(hotel.getBrand(), brand))
                .filter(hotel -> containsIgnoreCase(hotel.getAddress().getCity(), city))
                .filter(hotel -> containsIgnoreCase(hotel.getAddress().getCountry(), country))
                .filter(hotel -> hasAmenities(hotel, amenities))
                .map(hotelMapper::toShortResponse)
                .toList();
    }

    private boolean containsIgnoreCase(String value, String query) {
        if (query == null || query.isBlank()) {
            return true;
        }
        return value != null && value.toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT));
    }

    private boolean hasAmenities(Hotel hotel, Set<String> amenities) {
        if (amenities == null || amenities.isEmpty()) {
            return true;
        }

        return amenities.stream()
                .allMatch(requestedAmenity -> hotel.getAmenities()
                        .stream()
                        .anyMatch(hotelAmenity -> containsIgnoreCase(hotelAmenity, requestedAmenity)));
    }

}
