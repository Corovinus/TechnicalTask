package com.corovinus.technicaltask.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HotelFullResponse {

    private Long id;

    private String name;

    private String description;

    private String brand;

    private AddressResponse address;

    private ContactsResponse contacts;

    private ArrivalTimeResponse arrivalTime;

    private Set<String> amenities;
}
