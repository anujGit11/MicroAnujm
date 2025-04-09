package com.lcwd.rating.service.services.impl;

import com.lcwd.rating.service.entities.Rating;
import com.lcwd.rating.service.repositories.RatingRepository;
import com.lcwd.rating.service.services.RatingService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RatingServiceImpl implements RatingService {

    private RatingRepository ratingRepository;

    public RatingServiceImpl(RatingRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }

    @Override
    public Rating create(Rating rating) {
        Rating savedHotel = ratingRepository.save(rating);
        return savedHotel;
    }

    @Override
    public List<Rating> getRatings() {
        List<Rating> all = ratingRepository.findAll();
        return all;
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        List<Rating> byUserId = ratingRepository.findByUserId(userId);
        return byUserId;
    }

    @Override
    public List<Rating> getRatingByHotelId(String hotelId) {
        List<Rating> byHotelId = ratingRepository.findByHotelId(hotelId);
        return byHotelId;
    }
}
