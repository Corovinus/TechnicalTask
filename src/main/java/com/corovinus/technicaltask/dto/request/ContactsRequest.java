package com.corovinus.technicaltask.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactsRequest {
    @NotBlank
    private String phone;

    @Email
    @NotBlank
    private String email;
}
