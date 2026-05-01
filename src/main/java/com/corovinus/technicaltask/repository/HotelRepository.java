package com.corovinus.technicaltask.repository;

import com.corovinus.technicaltask.domain.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel, Long> {
}
