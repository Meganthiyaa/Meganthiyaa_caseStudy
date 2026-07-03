package com.example.caseStudy.service;

import java.util.List;

import com.example.caseStudy.dto.HotelOwnerDto;
import com.example.caseStudy.entity.HotelOwner;

public interface IHotelOwnerService {
	
	  public HotelOwner registerHotelOwner(HotelOwnerDto ownerDto);

	  public HotelOwner getHotelOwnerById(Long ownerId);

	  public List<HotelOwner> getAllHotelOwners();

	  public HotelOwner updateHotelOwner(Long ownerId, HotelOwnerDto ownerDto);

	  public void deleteHotelOwner(Long ownerId);
	
}
