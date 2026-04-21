package com.maxwellluan.events.services;

import java.util.List;

import com.maxwellluan.events.models.User;

public interface IUserService {

	public User addUser(User user);
	public User getUserById(Integer id);
	public User getUserByEmail(String email);
	public List<User> getAllUsers();
}
