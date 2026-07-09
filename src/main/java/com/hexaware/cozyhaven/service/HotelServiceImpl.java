package com.hexaware.cozyhaven.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.cozyhaven.dto.HotelDto;
import com.hexaware.cozyhaven.entity.Hotel;
import com.hexaware.cozyhaven.entity.HotelOwner;
import com.hexaware.cozyhaven.exception.HotelNotFoundException;
import com.hexaware.cozyhaven.exception.HotelOwnerNotFoundException;
import com.hexaware.cozyhaven.repository.HotelOwnerRepository;
import com.hexaware.cozyhaven.repository.HotelRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class HotelServiceImpl implements IHotelService {

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private HotelOwnerRepository hotelOwnerRepository;

    @Override
    public Hotel addHotel(HotelDto hotelDto) {

        HotelOwner owner = hotelOwnerRepository.findById(hotelDto.getOwnerId())
                .orElseThrow(() ->
                        new HotelOwnerNotFoundException("Hotel Owner not found."));

        Hotel hotel = new Hotel();

        hotel.setHotelName(hotelDto.getHotelName());
        hotel.setLocation(hotelDto.getLocation());
        hotel.setCity(hotelDto.getCity());
        hotel.setState(hotelDto.getState());
        hotel.setCountry(hotelDto.getCountry());
        hotel.setAddress(hotelDto.getAddress());
        hotel.setDescription(hotelDto.getDescription());
        hotel.setAmenities(hotelDto.getAmenities());
        hotel.setImageUrl(hotelDto.getImageUrl());
        hotel.setAverageRating(hotelDto.getAverageRating());
        hotel.setHotelOwner(owner);

        return hotelRepository.save(hotel);
    }

    @Override
    public Hotel getHotelById(Long hotelId) {

        return hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new HotelNotFoundException("Hotel not found with id : " + hotelId));
    }

    @Override
    public List<Hotel> getAllHotels() {

        return hotelRepository.findAll();
    }

    @Override
    public Hotel updateHotel(Long hotelId, HotelDto hotelDto) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new HotelNotFoundException("Hotel not found with id : " + hotelId));

        HotelOwner owner = hotelOwnerRepository.findById(hotelDto.getOwnerId())
                .orElseThrow(() ->
                        new HotelOwnerNotFoundException("Hotel Owner not found."));

        hotel.setHotelName(hotelDto.getHotelName());
        hotel.setLocation(hotelDto.getLocation());
        hotel.setCity(hotelDto.getCity());
        hotel.setState(hotelDto.getState());
        hotel.setCountry(hotelDto.getCountry());
        hotel.setAddress(hotelDto.getAddress());
        hotel.setDescription(hotelDto.getDescription());
        hotel.setAmenities(hotelDto.getAmenities());
        hotel.setImageUrl(hotelDto.getImageUrl());
        hotel.setAverageRating(hotelDto.getAverageRating());
        hotel.setHotelOwner(owner);

        return hotelRepository.save(hotel);
    }

    @Override
    public void deleteHotel(Long hotelId) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new HotelNotFoundException("Hotel not found with id : " + hotelId));

        hotelRepository.delete(hotel);
    }

    @Override
    public List<Hotel> getHotelsByCity(String city) {

        return hotelRepository.findByCityIgnoreCase(city);
    }

    @Override
    public List<Hotel> getHotelsByLocation(String location) {

        return hotelRepository.findByLocationIgnoreCase(location);
    }

    @Override
    public List<Hotel> searchHotelByName(String hotelName) {

        return hotelRepository.findByHotelNameContainingIgnoreCase(hotelName);
    }

    @Override
    public List<Hotel> getHotelsByOwner(Long ownerId) {

        HotelOwner owner = hotelOwnerRepository.findById(ownerId)
                .orElseThrow(() ->
                        new HotelOwnerNotFoundException("Hotel Owner not found."));

        return hotelRepository.findByHotelOwner(owner);
    }

    @Override
    public List<Hotel> getHotelsByCityAndRating(String city, double rating) {

        return hotelRepository.findByCityIgnoreCaseAndAverageRatingGreaterThanEqual(city, rating);
    }
}











