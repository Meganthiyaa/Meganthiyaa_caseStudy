package com.hexaware.cozyhaven.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hexaware.cozyhaven.dto.UserDto;
import com.hexaware.cozyhaven.entity.User;
import com.hexaware.cozyhaven.exception.UserNotFoundException;
import com.hexaware.cozyhaven.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User registerUser(UserDto userDto) {

        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new RuntimeException("Email already exists.");
        }

        if (userRepository.existsByPhoneNumber(userDto.getPhoneNumber())) {
            throw new RuntimeException("Phone number already exists.");
        }

        User user = new User();

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setGender(userDto.getGender());
        user.setPhoneNumber(userDto.getPhoneNumber());
        user.setAddress(userDto.getAddress());
        user.setRole("USER");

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

        if (!user.getEmail().equals(userDto.getEmail())
                && userRepository.existsByEmail(userDto.getEmail())) {

            throw new RuntimeException("Email already exists.");
        }

        if (!user.getPhoneNumber().equals(userDto.getPhoneNumber())
                && userRepository.existsByPhoneNumber(userDto.getPhoneNumber())) {

            throw new RuntimeException("Phone number already exists.");
        }

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());

        if (userDto.getPassword() != null && !userDto.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        }

        user.setGender(userDto.getGender());
        user.setPhoneNumber(userDto.getPhoneNumber());
        user.setAddress(userDto.getAddress());
        user.setRole("USER");

        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found with id: " + userId));

        userRepository.delete(user);
    }

}




























//package com.hexaware.cozyhaven.service;
//
//import java.util.List;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.hexaware.cozyhaven.dto.UserDto;
//import com.hexaware.cozyhaven.entity.User;
//import com.hexaware.cozyhaven.exception.UserNotFoundException;
//import com.hexaware.cozyhaven.repository.UserRepository;
//
//import jakarta.transaction.Transactional;
//
//
//@Service
//@Transactional
//public class UserServiceImpl implements IUserService{
//	
//	 @Autowired
//	 private UserRepository userRepository;
//	 
//	 @Autowired
//	 private PasswordEncoder passwordEncoder;
//
//	@Override
//	public User registerUser(UserDto userDto) {
//		 User user = new User();
//         user.setName(userDto.getName());
//	     user.setEmail(userDto.getEmail());
//	     user.setPassword(passwordEncoder.encode(userDto.getPassword()));
//         user.setGender(userDto.getGender());
//	     user.setPhoneNumber(userDto.getPhoneNumber());
//	     user.setAddress(userDto.getAddress());
//	     user.setRole("USER");
//	     return userRepository.save(user);
//	}
//
//	@Override
//	public User getUserById(Long userId) {
//	    return userRepository.findById(userId)
//	            .orElseThrow(() ->
//	                    new UserNotFoundException("User not found with id: " + userId));
//	}
//	@Override
//	public List<User> getAllUsers() {
//		 return userRepository.findAll();
//	}
//
//	@Override
//	public User updateUser(Long userId, UserDto userDto) {
//		User user = userRepository.findById(userId)
//				.orElseThrow(() ->
//        new UserNotFoundException("User not found with id: " + userId));
//
//        if(user != null) {
//            user.setName(userDto.getName());
//            user.setEmail(userDto.getEmail());
//            user.setPassword(passwordEncoder.encode(userDto.getPassword()));
//            user.setGender(userDto.getGender());
//            user.setPhoneNumber(userDto.getPhoneNumber());
//            user.setAddress(userDto.getAddress());
//            user.setRole("USER");
//            return userRepository.save(user);
//        }
//		return null;
//	}
//
//	@Override
//	public void deleteUser(Long userId) {
//		userRepository.deleteById(userId);
//		
//	}
//
//}
