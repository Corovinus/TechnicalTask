package com.corovinus.technicaltask.mapper;

import com.corovinus.technicaltask.domain.Address;
import com.corovinus.technicaltask.domain.ArrivalTime;
import com.corovinus.technicaltask.domain.Contacts;
import com.corovinus.technicaltask.domain.Hotel;
import com.corovinus.technicaltask.dto.request.AddressRequest;
import com.corovinus.technicaltask.dto.request.ArrivalTimeRequest;
import com.corovinus.technicaltask.dto.request.ContactsRequest;
import com.corovinus.technicaltask.dto.request.CreateHotelRequest;
import com.corovinus.technicaltask.dto.response.AddressResponse;
import com.corovinus.technicaltask.dto.response.ArrivalTimeResponse;
import com.corovinus.technicaltask.dto.response.ContactsResponse;
import com.corovinus.technicaltask.dto.response.HotelFullResponse;
import com.corovinus.technicaltask.dto.response.HotelShortResponse;
import org.springframework.stereotype.Component;

import java.util.LinkedHashSet;

@Component
public class HotelMapper {

    public HotelShortResponse toShortResponse(Hotel hotel) {
        return new HotelShortResponse(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                hotel.getAddress().toShortAddress(),
                hotel.getContacts().getPhone()
        );
    }

    public HotelFullResponse toFullResponse(Hotel hotel) {
        return new HotelFullResponse(
                hotel.getId(),
                hotel.getName(),
                hotel.getDescription(),
                hotel.getBrand(),
                toAddressResponse(hotel.getAddress()),
                toContactsResponse(hotel.getContacts()),
                toArrivalTimeResponse(hotel.getArrivalTime()),
                new LinkedHashSet<>(hotel.getAmenities())
        );
    }

    public Hotel toEntity(CreateHotelRequest request) {
        Hotel hotel = new Hotel();
        hotel.setName(request.getName());
        hotel.setDescription(request.getDescription());
        hotel.setBrand(request.getBrand());
        hotel.setAddress(toAddress(request.getAddress()));
        hotel.setContacts(toContacts(request.getContacts()));
        hotel.setArrivalTime(toArrivalTime(request.getArrivalTime()));
        return hotel;
    }

    private Address toAddress(AddressRequest request) {
        return new Address(
                request.getHouseNumber(),
                request.getStreet(),
                request.getCity(),
                request.getCountry(),
                request.getPostCode()
        );
    }

    private Contacts toContacts(ContactsRequest request) {
        return new Contacts(request.getPhone(), request.getEmail());
    }

    private ArrivalTime toArrivalTime(ArrivalTimeRequest request) {
        return new ArrivalTime(request.getCheckIn(), request.getCheckOut());
    }

    private AddressResponse toAddressResponse(Address address) {
        return new AddressResponse(
                address.getHouseNumber(),
                address.getStreet(),
                address.getCity(),
                address.getCountry(),
                address.getPostCode()
        );
    }

    private ContactsResponse toContactsResponse(Contacts contacts) {
        return new ContactsResponse(contacts.getPhone(), contacts.getEmail());
    }

    private ArrivalTimeResponse toArrivalTimeResponse(ArrivalTime arrivalTime) {
        return new ArrivalTimeResponse(arrivalTime.getCheckIn(), arrivalTime.getCheckOut());
    }
}
