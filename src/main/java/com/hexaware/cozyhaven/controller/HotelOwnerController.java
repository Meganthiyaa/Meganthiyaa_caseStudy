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
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.cozyhaven.dto.HotelOwnerDto;
import com.hexaware.cozyhaven.entity.HotelOwner;
import com.hexaware.cozyhaven.service.IHotelOwnerService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/owners")
public class HotelOwnerController {

    @Autowired
    private IHotelOwnerService hotelOwnerService;

    @PostMapping("/register")
    public HotelOwner registerHotelOwner(@RequestBody HotelOwnerDto ownerDto) {
        return hotelOwnerService.registerHotelOwner(ownerDto);
    }

    @GetMapping("/{id}")
    public HotelOwner getHotelOwnerById(@PathVariable Long id) {
        return hotelOwnerService.getHotelOwnerById(id);
    }

    @GetMapping
    public List<HotelOwner> getAllHotelOwners() {
        return hotelOwnerService.getAllHotelOwners();
    }

    @PutMapping("/{id}")
    public HotelOwner updateHotelOwner(@PathVariable Long id,
                                       @RequestBody HotelOwnerDto ownerDto) {
        return hotelOwnerService.updateHotelOwner(id, ownerDto);
    }

    @DeleteMapping("/{id}")
    public void deleteHotelOwner(@PathVariable Long id) {
        hotelOwnerService.deleteHotelOwner(id);
    }
}