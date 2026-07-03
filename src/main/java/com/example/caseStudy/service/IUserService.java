package com.example.caseStudy.service;

import java.util.List;

import com.example.caseStudy.dto.UserDto;
import com.example.caseStudy.entity.User;

public interface IUserService {
	public User registerUser(UserDto userDto);

    public User getUserById(Long userId);

    public List<User> getAllUsers();

    public User updateUser(Long userId, UserDto userDto);

    public void deleteUser(Long userId);
}
