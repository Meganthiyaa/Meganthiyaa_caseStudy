package com.hexaware.cozyhaven.service;

import java.util.List;

import com.hexaware.cozyhaven.dto.HotelDto;
import com.hexaware.cozyhaven.entity.Hotel;

public interface IHotelService {

	 public Hotel addHotel(HotelDto hotelDto);

	 public Hotel getHotelById(Long hotelId);

	 public List<Hotel> getAllHotels();

	 public Hotel updateHotel(Long hotelId, HotelDto hotelDto);

      public void deleteHotel(Long hotelId);
      
      public List<Hotel> getHotelsByCity(String city);

      public List<Hotel> getHotelsByLocation(String location);

      public List<Hotel> searchHotelByName(String hotelName);

      public List<Hotel> getHotelsByOwner(Long ownerId);

      public List<Hotel> getHotelsByCityAndRating(String city, double rating);
}
