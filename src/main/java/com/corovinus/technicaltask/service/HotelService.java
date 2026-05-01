package com.corovinus.technicaltask.service;

import com.corovinus.technicaltask.domain.Hotel;
import com.corovinus.technicaltask.dto.request.CreateHotelRequest;
import com.corovinus.technicaltask.dto.response.HotelFullResponse;
import com.corovinus.technicaltask.dto.response.HotelShortResponse;
import com.corovinus.technicaltask.exception.EntityNotFoundException;
import com.corovinus.technicaltask.mapper.HotelMapper;
import com.corovinus.technicaltask.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    @Transactional(readOnly = true)
    public List<HotelShortResponse> getAllHotels() {
        return hotelRepository.findAll()
                .stream()
                .map(hotelMapper::toShortResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public HotelFullResponse getHotelById(Long id) {
        Hotel hotel = getHotelEntityById(id);
        return hotelMapper.toFullResponse(hotel);
    }

    @Transactional
    public HotelShortResponse createHotel(CreateHotelRequest request) {
        Hotel hotel = hotelMapper.toEntity(request);
        Hotel savedHotel = hotelRepository.save(hotel);

        return hotelMapper.toShortResponse(savedHotel);
    }

    @Transactional
    public void addAmenities(Long hotelId, Set<String> amenities) {
        Hotel hotel = getHotelEntityById(hotelId);
        hotel.addAmenities(amenities);
        hotelRepository.save(hotel);
    }

    private Hotel getHotelEntityById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> EntityNotFoundException.hotel(id));
    }
}
