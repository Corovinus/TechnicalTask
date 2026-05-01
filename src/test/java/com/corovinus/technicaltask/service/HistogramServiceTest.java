package com.corovinus.technicaltask.service;

import com.corovinus.technicaltask.domain.Address;
import com.corovinus.technicaltask.domain.ArrivalTime;
import com.corovinus.technicaltask.domain.Contacts;
import com.corovinus.technicaltask.domain.Hotel;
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
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HistogramServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    private HistogramService histogramService;

    @BeforeEach
    void setUp() {
        histogramService = new HistogramService(hotelRepository);
    }

    @Test
    void getHistogramGroupsByCity() {
        when(hotelRepository.findAll()).thenReturn(List.of(
                hotel(1L, "Hilton", "Minsk", "Belarus", Set.of()),
                hotel(2L, "Local", "Minsk", "Belarus", Set.of()),
                hotel(3L, "Hilton", "Moscow", "Russia", Set.of())
        ));

        assertThat(histogramService.getHistogram("city"))
                .containsEntry("Minsk", 2L)
                .containsEntry("Moscow", 1L);
    }

    @Test
    void getHistogramGroupsByAmenities() {
        when(hotelRepository.findAll()).thenReturn(List.of(
                hotel(1L, "Hilton", "Minsk", "Belarus", Set.of("Free WiFi", "Fitness center")),
                hotel(2L, "Local", "Minsk", "Belarus", Set.of("Free WiFi"))
        ));

        assertThat(histogramService.getHistogram("amenities"))
                .containsEntry("Free WiFi", 2L)
                .containsEntry("Fitness center", 1L);
    }

    @Test
    void getHistogramRejectsUnsupportedParameter() {
        assertThatThrownBy(() -> histogramService.getHistogram("name"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Unsupported histogram parameter: name");
    }

    private Hotel hotel(Long id, String brand, String city, String country, Set<String> amenities) {
        Hotel hotel = new Hotel();
        hotel.setId(id);
        hotel.setName("Hotel " + id);
        hotel.setDescription("Description");
        hotel.setBrand(brand);
        hotel.setAddress(new Address(9, "Pobediteley Avenue", city, country, "220004"));
        hotel.setContacts(new Contacts("+375 17 309-80-00", "doubletreeminsk.info@hilton.com"));
        hotel.setArrivalTime(new ArrivalTime(LocalTime.of(14, 0), LocalTime.of(12, 0)));
        hotel.setAmenities(amenities);
        return hotel;
    }
}
