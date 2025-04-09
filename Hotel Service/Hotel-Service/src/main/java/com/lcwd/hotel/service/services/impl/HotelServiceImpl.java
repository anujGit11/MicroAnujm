package com.lcwd.hotel.service.services.impl;

import com.lcwd.hotel.service.entities.Hotel;
import com.lcwd.hotel.service.exceptions.DuplicateResourceException;
import com.lcwd.hotel.service.exceptions.ResourceNotFoundException;
import com.lcwd.hotel.service.repositories.HotelRepository;
import com.lcwd.hotel.service.services.HotelService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService {

    private HotelRepository hotelRepository;

    public HotelServiceImpl(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    @Override
    public Hotel createHotel(Hotel hotel) {

        if (hotelRepository.existsByNameAndLocation(hotel.getName(), hotel.getLocation())) {
            throw new DuplicateResourceException("Hotel with same name and location already exists!");
        }
        String hotelId = UUID.randomUUID().toString();
        hotel.setId(hotelId);
        return hotelRepository.save(hotel);
    }

    @Override
    public Hotel getHotelById(String id) {
        return hotelRepository.findById(id).orElseThrow
                (() -> new ResourceNotFoundException("hotel with given id not found !!"));
    }

    @Override
    public List<Hotel> getAllHotels() {
        return  hotelRepository.findAll();
    }

    @Override
    public Hotel deleteHotelById(String hotelId) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + hotelId));
       hotelRepository.delete(hotel);
        return hotel;
    }
}
