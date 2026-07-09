package com.hexaware.cozyhaven.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hexaware.cozyhaven.dto.HotelOwnerDto;
import com.hexaware.cozyhaven.entity.HotelOwner;
import com.hexaware.cozyhaven.exception.HotelOwnerNotFoundException;
import com.hexaware.cozyhaven.repository.HotelOwnerRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class HotelOwnerServiceImpl implements IHotelOwnerService {

    @Autowired
    private HotelOwnerRepository hotelOwnerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public HotelOwner registerHotelOwner(HotelOwnerDto ownerDto) {

        if (hotelOwnerRepository.existsByEmail(ownerDto.getEmail())) {
            throw new RuntimeException("Email already exists.");
        }

        if (hotelOwnerRepository.existsByPhoneNumber(ownerDto.getPhoneNumber())) {
            throw new RuntimeException("Phone number already exists.");
        }

        HotelOwner owner = new HotelOwner();

        owner.setName(ownerDto.getName());
        owner.setEmail(ownerDto.getEmail());
        owner.setPassword(passwordEncoder.encode(ownerDto.getPassword()));
        owner.setGender(ownerDto.getGender());
        owner.setPhoneNumber(ownerDto.getPhoneNumber());
        owner.setAddress(ownerDto.getAddress());
        owner.setRole(ownerDto.getRole());

        return hotelOwnerRepository.save(owner);
    }

    @Override
    public HotelOwner getHotelOwnerById(Long ownerId) {

        return hotelOwnerRepository.findById(ownerId)
                .orElseThrow(() ->
                        new HotelOwnerNotFoundException(
                                "Hotel Owner not found with id : " + ownerId));
    }

    @Override
    public List<HotelOwner> getAllHotelOwners() {

        return hotelOwnerRepository.findAll();
    }

    @Override
    public HotelOwner updateHotelOwner(Long ownerId, HotelOwnerDto ownerDto) {

        HotelOwner owner = hotelOwnerRepository.findById(ownerId)
                .orElseThrow(() ->
                        new HotelOwnerNotFoundException(
                                "Hotel Owner not found with id : " + ownerId));

        if (!owner.getEmail().equals(ownerDto.getEmail())
                && hotelOwnerRepository.existsByEmail(ownerDto.getEmail())) {

            throw new RuntimeException("Email already exists.");
        }

        if (!owner.getPhoneNumber().equals(ownerDto.getPhoneNumber())
                && hotelOwnerRepository.existsByPhoneNumber(ownerDto.getPhoneNumber())) {

            throw new RuntimeException("Phone number already exists.");
        }

        owner.setName(ownerDto.getName());
        owner.setEmail(ownerDto.getEmail());

        if (ownerDto.getPassword() != null && !ownerDto.getPassword().isBlank()) {
            owner.setPassword(passwordEncoder.encode(ownerDto.getPassword()));
        }

        owner.setGender(ownerDto.getGender());
        owner.setPhoneNumber(ownerDto.getPhoneNumber());
        owner.setAddress(ownerDto.getAddress());
        owner.setRole(ownerDto.getRole());

        return hotelOwnerRepository.save(owner);
    }

    @Override
    public void deleteHotelOwner(Long ownerId) {

        HotelOwner owner = hotelOwnerRepository.findById(ownerId)
                .orElseThrow(() ->
                        new HotelOwnerNotFoundException(
                                "Hotel Owner not found with id : " + ownerId));

        hotelOwnerRepository.delete(owner);
    }
}

























//package com.hexaware.cozyhaven.service;
//
//
//import java.util.List;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.hexaware.cozyhaven.dto.HotelOwnerDto;
//import com.hexaware.cozyhaven.entity.HotelOwner;
//import com.hexaware.cozyhaven.exception.HotelOwnerNotFoundException;
//import com.hexaware.cozyhaven.repository.HotelOwnerRepository;
//
//import jakarta.transaction.Transactional;
//
//import org.springframework.security.crypto.password.PasswordEncoder;
//@Service
//@Transactional
//public class HotelOwnerServiceImpl implements IHotelOwnerService{
//
//	
//	 @Autowired
//	    private HotelOwnerRepository hotelOwnerRepository;
//	 
//	 @Autowired
//	 private PasswordEncoder passwordEncoder;
//
//	    @Override
//	    public HotelOwner registerHotelOwner(HotelOwnerDto ownerDto) {
//
//	        HotelOwner owner = new HotelOwner();
//
//	        owner.setName(ownerDto.getName());
//	        owner.setEmail(ownerDto.getEmail());
//	        owner.setPassword(passwordEncoder.encode(ownerDto.getPassword()));;
//	        owner.setGender(ownerDto.getGender());
//	        owner.setPhoneNumber(ownerDto.getPhoneNumber());
//	        owner.setAddress(ownerDto.getAddress());
//	        owner.setRole("OWNER");
//
//	        return hotelOwnerRepository.save(owner);
//	    }
//
//	    @Override
//	    public HotelOwner getHotelOwnerById(Long ownerId) {
//	        return hotelOwnerRepository.findById(ownerId).orElseThrow(() ->
//	        new HotelOwnerNotFoundException(
//	                "Hotel Owner not found with id: " + ownerId));
//	    }
//
//	    @Override
//	    public List<HotelOwner> getAllHotelOwners() {
//	        return hotelOwnerRepository.findAll();
//	    }
//
//	    @Override
//	    public HotelOwner updateHotelOwner(Long ownerId, HotelOwnerDto ownerDto) {
//
//	        HotelOwner owner = hotelOwnerRepository.findById(ownerId).orElseThrow(() ->
//	        new HotelOwnerNotFoundException(
//	                "Hotel Owner not found with id: " + ownerId));
//
//	        if (owner != null) {
//
//	            owner.setName(ownerDto.getName());
//	            owner.setEmail(ownerDto.getEmail());
//	            owner.setPassword(passwordEncoder.encode(ownerDto.getPassword()));
//	            owner.setGender(ownerDto.getGender());
//	            owner.setPhoneNumber(ownerDto.getPhoneNumber());
//	            owner.setAddress(ownerDto.getAddress());
//	            owner.setRole("OWNER");
//	            
//
//	            return hotelOwnerRepository.save(owner);
//	        }
//
//	        return null;
//	    }
//
//	    @Override
//	    public void deleteHotelOwner(Long ownerId) {
//	        hotelOwnerRepository.deleteById(ownerId);
//	    }
//	}