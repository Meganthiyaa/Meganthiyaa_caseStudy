package com.hexaware.cozyhaven.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.cozyhaven.dto.HotelDto;
import com.hexaware.cozyhaven.entity.Hotel;
import com.hexaware.cozyhaven.service.IHotelService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/hotels")
public class HotelController {

    @Autowired
    private IHotelService hotelService;

    @PostMapping
    public Hotel addHotel(@RequestBody HotelDto hotelDto) {
        return hotelService.addHotel(hotelDto);
    }

    @GetMapping("/{id}")
    public Hotel getHotelById(@PathVariable Long id) {
        return hotelService.getHotelById(id);
    }

    @GetMapping
    public List<Hotel> getAllHotels() {
        return hotelService.getAllHotels();
    }

    @PutMapping("/{id}")
    public Hotel updateHotel(@PathVariable Long id,
                             @RequestBody HotelDto hotelDto) {
        return hotelService.updateHotel(id, hotelDto);
    }

    @DeleteMapping("/{id}")
    public void deleteHotel(@PathVariable Long id) {
        hotelService.deleteHotel(id);
    }
    
    @GetMapping("/search")
    public List<Hotel> searchHotels(@RequestParam String location) {

        return hotelService.getHotelsByLocation(location);

    }
    @GetMapping("/city/{city}")
    public List<Hotel> getHotelsByCity(@PathVariable String city) {

        return hotelService.getHotelsByCity(city);

    }


    @GetMapping("/name")
    public List<Hotel> searchHotelByName(@RequestParam String hotelName) {

        return hotelService.searchHotelByName(hotelName);

    }


    @GetMapping("/owner/{ownerId}")
    public List<Hotel> getHotelsByOwner(@PathVariable Long ownerId) {

        return hotelService.getHotelsByOwner(ownerId);

    }


    @GetMapping("/rating")
    public List<Hotel> getHotelsByCityAndRating(
            @RequestParam String city,
            @RequestParam double rating) {

        return hotelService.getHotelsByCityAndRating(city, rating);

    }
}