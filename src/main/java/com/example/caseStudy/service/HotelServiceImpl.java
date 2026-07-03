package com.example.caseStudy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.caseStudy.dto.HotelDto;
import com.example.caseStudy.entity.Hotel;
import com.example.caseStudy.exception.HotelNotFoundException;
import com.example.caseStudy.repository.HotelRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class HotelServiceImpl implements IHotelService{

	
	 @Autowired
	 private HotelRepository hotelRepository;
	 
	@Override
	public Hotel addHotel(HotelDto hotelDto) {
		 
		    Hotel hotel = new Hotel();
	        hotel.setHotelName(hotelDto.getHotelName());
	        hotel.setLocation(hotelDto.getLocation());
	        hotel.setDescription(hotelDto.getDescription());
	        hotel.setAmenities(hotelDto.getAmenities());
	        hotel.setImageUrl(hotelDto.getImageUrl());

	        return hotelRepository.save(hotel);
	    }

	    @Override
	    public Hotel getHotelById(Long hotelId) {
	        return hotelRepository.findById(hotelId).orElseThrow(() ->
	        new HotelNotFoundException(
	                "Hotel not found with id: " + hotelId));
	    }

	    @Override
	    public List<Hotel> getAllHotels() {
	        return hotelRepository.findAll();
	    }

	    @Override
	    public Hotel updateHotel(Long hotelId, HotelDto hotelDto) {

	        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(() ->
	        new HotelNotFoundException(
	                "Hotel not found with id: " + hotelId));

	        if (hotel != null) {

	            hotel.setHotelName(hotelDto.getHotelName());
	            hotel.setLocation(hotelDto.getLocation());
	            hotel.setDescription(hotelDto.getDescription());
	            hotel.setAmenities(hotelDto.getAmenities());
	            hotel.setImageUrl(hotelDto.getImageUrl());

	            return hotelRepository.save(hotel);
	        }

	        return null;
	    }

	    @Override
	    public void deleteHotel(Long hotelId) {
	        hotelRepository.deleteById(hotelId);
	    }
	}