package com.example.caseStudy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.caseStudy.dto.HotelOwnerDto;
import com.example.caseStudy.entity.HotelOwner;
import com.example.caseStudy.exception.HotelOwnerNotFoundException;
import com.example.caseStudy.repository.HotelOwnerRepository;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class HotelOwnerServiceImpl implements IHotelOwnerService{

	
	 @Autowired
	    private HotelOwnerRepository hotelOwnerRepository;

	    @Override
	    public HotelOwner registerHotelOwner(HotelOwnerDto ownerDto) {

	        HotelOwner owner = new HotelOwner();

	        owner.setName(ownerDto.getName());
	        owner.setEmail(ownerDto.getEmail());
	        owner.setPassword(ownerDto.getPassword());
	        owner.setGender(ownerDto.getGender());
	        owner.setPhoneNumber(ownerDto.getPhoneNumber());
	        owner.setAddress(ownerDto.getAddress());

	        return hotelOwnerRepository.save(owner);
	    }

	    @Override
	    public HotelOwner getHotelOwnerById(Long ownerId) {
	        return hotelOwnerRepository.findById(ownerId).orElseThrow(() ->
	        new HotelOwnerNotFoundException(
	                "Hotel Owner not found with id: " + ownerId));
	    }

	    @Override
	    public List<HotelOwner> getAllHotelOwners() {
	        return hotelOwnerRepository.findAll();
	    }

	    @Override
	    public HotelOwner updateHotelOwner(Long ownerId, HotelOwnerDto ownerDto) {

	        HotelOwner owner = hotelOwnerRepository.findById(ownerId).orElseThrow(() ->
	        new HotelOwnerNotFoundException(
	                "Hotel Owner not found with id: " + ownerId));

	        if (owner != null) {

	            owner.setName(ownerDto.getName());
	            owner.setEmail(ownerDto.getEmail());
	            owner.setPassword(ownerDto.getPassword());
	            owner.setGender(ownerDto.getGender());
	            owner.setPhoneNumber(ownerDto.getPhoneNumber());
	            owner.setAddress(ownerDto.getAddress());

	            return hotelOwnerRepository.save(owner);
	        }

	        return null;
	    }

	    @Override
	    public void deleteHotelOwner(Long ownerId) {
	        hotelOwnerRepository.deleteById(ownerId);
	    }
	}