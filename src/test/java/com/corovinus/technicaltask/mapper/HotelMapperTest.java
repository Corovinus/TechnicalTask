package com.corovinus.technicaltask.mapper;

import com.corovinus.technicaltask.domain.Address;
import com.corovinus.technicaltask.domain.ArrivalTime;
import com.corovinus.technicaltask.domain.Contacts;
import com.corovinus.technicaltask.domain.Hotel;
import com.corovinus.technicaltask.dto.request.AddressRequest;
import com.corovinus.technicaltask.dto.request.ArrivalTimeRequest;
import com.corovinus.technicaltask.dto.request.ContactsRequest;
import com.corovinus.technicaltask.dto.request.CreateHotelRequest;
import com.corovinus.technicaltask.dto.response.HotelFullResponse;
import com.corovinus.technicaltask.dto.response.HotelShortResponse;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class HotelMapperTest {

    private final HotelMapper mapper = new HotelMapper();

    @Test
    void toShortResponseMapsRequiredFields() {
        Hotel hotel = hotel();

        HotelShortResponse response = mapper.toShortResponse(hotel);

        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getName()).isEqualTo("DoubleTree by Hilton Minsk");
        assertThat(response.getDescription()).isEqualTo("Description");
        assertThat(response.getAddress()).isEqualTo("9 Pobediteley Avenue, Minsk, 220004, Belarus");
        assertThat(response.getPhone()).isEqualTo("+375 17 309-80-00");
    }

    @Test
    void toFullResponseMapsNestedFieldsAndAmenities() {
        Hotel hotel = hotel();

        HotelFullResponse response = mapper.toFullResponse(hotel);

        assertThat(response.getBrand()).isEqualTo("Hilton");
        assertThat(response.getAddress().getCity()).isEqualTo("Minsk");
        assertThat(response.getContacts().getEmail()).isEqualTo("doubletreeminsk.info@hilton.com");
        assertThat(response.getArrivalTime().getCheckIn()).isEqualTo(LocalTime.of(14, 0));
        assertThat(response.getAmenities()).containsExactlyInAnyOrder("Free WiFi", "Fitness center");
    }

    @Test
    void toEntityMapsCreateRequest() {
        CreateHotelRequest request = new CreateHotelRequest(
                "DoubleTree by Hilton Minsk",
                "Description",
                "Hilton",
                new AddressRequest(9, "Pobediteley Avenue", "Minsk", "Belarus", "220004"),
                new ContactsRequest("+375 17 309-80-00", "doubletreeminsk.info@hilton.com"),
                new ArrivalTimeRequest(LocalTime.of(14, 0), LocalTime.of(12, 0))
        );

        Hotel hotel = mapper.toEntity(request);

        assertThat(hotel.getName()).isEqualTo(request.getName());
        assertThat(hotel.getBrand()).isEqualTo(request.getBrand());
        assertThat(hotel.getAddress().getCountry()).isEqualTo("Belarus");
        assertThat(hotel.getContacts().getPhone()).isEqualTo("+375 17 309-80-00");
        assertThat(hotel.getArrivalTime().getCheckOut()).isEqualTo(LocalTime.of(12, 0));
        assertThat(hotel.getAmenities()).isEmpty();
    }

    private Hotel hotel() {
        Hotel hotel = new Hotel();
        hotel.setId(1L);
        hotel.setName("DoubleTree by Hilton Minsk");
        hotel.setDescription("Description");
        hotel.setBrand("Hilton");
        hotel.setAddress(new Address(9, "Pobediteley Avenue", "Minsk", "Belarus", "220004"));
        hotel.setContacts(new Contacts("+375 17 309-80-00", "doubletreeminsk.info@hilton.com"));
        hotel.setArrivalTime(new ArrivalTime(LocalTime.of(14, 0), LocalTime.of(12, 0)));
        hotel.setAmenities(Set.of("Free WiFi", "Fitness center"));
        return hotel;
    }
}
