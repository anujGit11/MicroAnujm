package com.lcwd.hotel.service.services;

import com.lcwd.hotel.service.entities.Hotel;

import java.util.List;

public interface HotelService {

    Hotel createHotel(Hotel hotel);

    Hotel getHotelById(String id);

    List<Hotel> getAllHotels();

    Hotel deleteHotelById(String hotelId);

}
