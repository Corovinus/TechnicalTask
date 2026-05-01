package com.corovinus.technicaltask.service;

import com.corovinus.technicaltask.domain.Address;
import com.corovinus.technicaltask.domain.ArrivalTime;
import com.corovinus.technicaltask.domain.Contacts;
import com.corovinus.technicaltask.domain.Hotel;
import com.corovinus.technicaltask.dto.request.AddressRequest;
import com.corovinus.technicaltask.dto.request.ArrivalTimeRequest;
import com.corovinus.technicaltask.dto.request.ContactsRequest;
import com.corovinus.technicaltask.dto.request.CreateHotelRequest;
import com.corovinus.technicaltask.exception.EntityNotFoundException;
import com.corovinus.technicaltask.mapper.HotelMapper;
import com.corovinus.technicaltask.repository.HotelRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    private final HotelMapper hotelMapper = new HotelMapper();

    private HotelService hotelService;

    @BeforeEach
    void setUp() {
        hotelService = new HotelService(hotelRepository, hotelMapper);
    }

    @Test
    void getAllHotelsReturnsShortResponses() {
        Hotel hotel = hotel(1L, "DoubleTree by Hilton Minsk", "Hilton", "Minsk", Set.of());
        when(hotelRepository.findAll()).thenReturn(List.of(hotel));

        assertThat(hotelService.getAllHotels())
                .singleElement()
                .satisfies(response -> {
                    assertThat(response.getId()).isEqualTo(1L);
                    assertThat(response.getAddress()).contains("Minsk");
                });
    }

    @Test
    void getHotelByIdThrowsWhenHotelIsMissing() {
        when(hotelRepository.findById(42L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> hotelService.getHotelById(42L))
                .isInstanceOf(EntityNotFoundException.class)
                .hasMessage("Hotel with id 42 not found");
    }

    @Test
    void createHotelSavesMappedEntity() {
        CreateHotelRequest request = createRequest();
        when(hotelRepository.save(any(Hotel.class))).thenAnswer(invocation -> {
            Hotel saved = invocation.getArgument(0);
            saved.setId(10L);
            return saved;
        });

        assertThat(hotelService.createHotel(request).getId()).isEqualTo(10L);

        ArgumentCaptor<Hotel> captor = ArgumentCaptor.forClass(Hotel.class);
        verify(hotelRepository).save(captor.capture());
        assertThat(captor.getValue().getBrand()).isEqualTo("Hilton");
        assertThat(captor.getValue().getAddress().getCity()).isEqualTo("Minsk");
    }

    @Test
    void addAmenitiesAddsToExistingAmenities() {
        Hotel hotel = hotel(1L, "DoubleTree by Hilton Minsk", "Hilton", "Minsk", Set.of("Free WiFi"));
        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));

        hotelService.addAmenities(1L, Set.of("Fitness center"));

        assertThat(hotel.getAmenities()).containsExactlyInAnyOrder("Free WiFi", "Fitness center");
        verify(hotelRepository).save(hotel);
    }

    private CreateHotelRequest createRequest() {
        return new CreateHotelRequest(
                "DoubleTree by Hilton Minsk",
                "Description",
                "Hilton",
                new AddressRequest(9, "Pobediteley Avenue", "Minsk", "Belarus", "220004"),
                new ContactsRequest("+375 17 309-80-00", "doubletreeminsk.info@hilton.com"),
                new ArrivalTimeRequest(LocalTime.of(14, 0), LocalTime.of(12, 0))
        );
    }

    private Hotel hotel(Long id, String name, String brand, String city, Set<String> amenities) {
        Hotel hotel = new Hotel();
        hotel.setId(id);
        hotel.setName(name);
        hotel.setDescription("Description");
        hotel.setBrand(brand);
        hotel.setAddress(new Address(9, "Pobediteley Avenue", city, "Belarus", "220004"));
        hotel.setContacts(new Contacts("+375 17 309-80-00", "doubletreeminsk.info@hilton.com"));
        hotel.setArrivalTime(new ArrivalTime(LocalTime.of(14, 0), LocalTime.of(12, 0)));
        hotel.setAmenities(amenities);
        return hotel;
    }
}
