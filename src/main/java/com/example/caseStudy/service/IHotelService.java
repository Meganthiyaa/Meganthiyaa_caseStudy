package com.example.caseStudy.service;

import java.util.List;

import com.example.caseStudy.dto.HotelDto;
import com.example.caseStudy.entity.Hotel;

public interface IHotelService {

	 public Hotel addHotel(HotelDto hotelDto);

	 public Hotel getHotelById(Long hotelId);

	 public List<Hotel> getAllHotels();

	 public Hotel updateHotel(Long hotelId, HotelDto hotelDto);

      public void deleteHotel(Long hotelId);
}
