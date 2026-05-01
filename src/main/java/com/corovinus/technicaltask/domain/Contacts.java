package com.corovinus.technicaltask.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class Contacts {
    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String email;
}
