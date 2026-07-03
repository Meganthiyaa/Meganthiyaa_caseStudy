package com.example.caseStudy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.caseStudy.dto.UserDto;
import com.example.caseStudy.entity.User;
import com.example.caseStudy.exception.UserNotFoundException;
import com.example.caseStudy.repository.UserRepository;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class UserServiceImpl implements IUserService{
	
	 @Autowired
	 private UserRepository userRepository;

	@Override
	public User registerUser(UserDto userDto) {
		 User user = new User();
         user.setName(userDto.getName());
	     user.setEmail(userDto.getEmail());
	     user.setPassword(userDto.getPassword());
         user.setGender(userDto.getGender());
	     user.setPhoneNumber(userDto.getPhoneNumber());
	     user.setAddress(userDto.getAddress());

	     return userRepository.save(user);
	}

	@Override
	public User getUserById(Long userId) {
	    return userRepository.findById(userId)
	            .orElseThrow(() ->
	                    new UserNotFoundException("User not found with id: " + userId));
	}
	@Override
	public List<User> getAllUsers() {
		 return userRepository.findAll();
	}

	@Override
	public User updateUser(Long userId, UserDto userDto) {
		User user = userRepository.findById(userId)
				.orElseThrow(() ->
        new UserNotFoundException("User not found with id: " + userId));

        if(user != null) {
            user.setName(userDto.getName());
            user.setEmail(userDto.getEmail());
            user.setPassword(userDto.getPassword());
            user.setGender(userDto.getGender());
            user.setPhoneNumber(userDto.getPhoneNumber());
            user.setAddress(userDto.getAddress());
            return userRepository.save(user);
        }
		return null;
	}

	@Override
	public void deleteUser(Long userId) {
		userRepository.deleteById(userId);
		
	}

}
