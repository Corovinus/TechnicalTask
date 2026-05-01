package com.corovinus.technicaltask.service;

import com.corovinus.technicaltask.domain.Address;
import com.corovinus.technicaltask.domain.ArrivalTime;
import com.corovinus.technicaltask.domain.Contacts;
import com.corovinus.technicaltask.domain.Hotel;
import com.corovinus.technicaltask.mapper.HotelMapper;
import com.corovinus.technicaltask.repository.HotelRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    private SearchService searchService;

    @BeforeEach
    void setUp() {
        searchService = new SearchService(hotelRepository, new HotelMapper());
    }

    @Test
    void searchFiltersByCity() {
        when(hotelRepository.findAll()).thenReturn(List.of(
                hotel(1L, "DoubleTree by Hilton Minsk", "Hilton", "Minsk", "Belarus", Set.of("Free WiFi")),
                hotel(2L, "Hilton Moscow", "Hilton", "Moscow", "Russia", Set.of("Free WiFi"))
        ));

        assertThat(searchService.search(null, null, "minsk", null, null))
                .singleElement()
                .satisfies(response -> assertThat(response.getName()).isEqualTo("DoubleTree by Hilton Minsk"));
    }

    @Test
    void searchFiltersByAllRequestedAmenities() {
        when(hotelRepository.findAll()).thenReturn(List.of(
                hotel(1L, "Hotel One", "Brand", "Minsk", "Belarus", Set.of("Free WiFi", "Fitness center")),
                hotel(2L, "Hotel Two", "Brand", "Minsk", "Belarus", Set.of("Free WiFi"))
        ));

        assertThat(searchService.search(null, null, null, null, Set.of("free wifi", "fitness center")))
                .extracting("name")
                .containsExactly("Hotel One");
    }

    @Test
    void searchFiltersByNameBrandAndCountry() {
        when(hotelRepository.findAll()).thenReturn(List.of(
                hotel(1L, "DoubleTree by Hilton Minsk", "Hilton", "Minsk", "Belarus", Set.of()),
                hotel(2L, "Independent Hotel", "Local", "Minsk", "Belarus", Set.of())
        ));

        assertThat(searchService.search("double", "hil", null, "bel", null))
                .extracting("id")
                .containsExactly(1L);
    }

    private Hotel hotel(Long id, String name, String brand, String city, String country, Set<String> amenities) {
        Hotel hotel = new Hotel();
        hotel.setId(id);
        hotel.setName(name);
        hotel.setDescription("Description");
        hotel.setBrand(brand);
        hotel.setAddress(new Address(9, "Pobediteley Avenue", city, country, "220004"));
        hotel.setContacts(new Contacts("+375 17 309-80-00", "doubletreeminsk.info@hilton.com"));
        hotel.setArrivalTime(new ArrivalTime(LocalTime.of(14, 0), LocalTime.of(12, 0)));
        hotel.setAmenities(amenities);
        return hotel;
    }
}
