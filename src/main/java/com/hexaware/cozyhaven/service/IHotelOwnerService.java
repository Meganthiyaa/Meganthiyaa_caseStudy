package com.hexaware.cozyhaven.service;

import java.util.List;

import com.hexaware.cozyhaven.dto.HotelOwnerDto;
import com.hexaware.cozyhaven.entity.HotelOwner;

public interface IHotelOwnerService {
	
	  public HotelOwner registerHotelOwner(HotelOwnerDto ownerDto);

	  public HotelOwner getHotelOwnerById(Long ownerId);

	  public List<HotelOwner> getAllHotelOwners();

	  public HotelOwner updateHotelOwner(Long ownerId, HotelOwnerDto ownerDto);

	  public void deleteHotelOwner(Long ownerId);
	
}
