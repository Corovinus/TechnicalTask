package com.corovinus.technicaltask.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateHotelRequest {

    @NotBlank
    private String name;

    private String description;

    @NotBlank
    private String brand;

    @Valid
    @NotNull
    private AddressRequest address;

    @Valid
    @NotNull
    private ContactsRequest contacts;

    @Valid
    @NotNull
    private ArrivalTimeRequest arrivalTime;
}
