package com.hexaware.cozyhaven.service;

import java.util.List;

import com.hexaware.cozyhaven.dto.UserDto;
import com.hexaware.cozyhaven.entity.User;

public interface IUserService {
	public User registerUser(UserDto userDto);

    public User getUserById(Long userId);

    public List<User> getAllUsers();

    public User updateUser(Long userId, UserDto userDto);

    public void deleteUser(Long userId);
}
