package com.corovinus.technicaltask.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressResponse {

    private Integer houseNumber;

    private String street;

    private String city;

    private String country;

    private String postCode;
}
