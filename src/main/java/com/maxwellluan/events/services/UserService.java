package com.maxwellluan.events.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maxwellluan.events.exceptions.ResourceNotFoundException;
import com.maxwellluan.events.models.User;
import com.maxwellluan.events.repositories.UserRepository;

@Service
public class UserService implements IUserService {

	@Autowired
	private UserRepository repository;
	
	@Override
	public User addUser(User user) {
		return repository.save(user);
	}

	@Override
	public User getUserById(Integer id) {
		return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User " + id + " not exists."));
	}

	@Override
	public User getUserByEmail(String email) {
		return repository.findUserByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Email " + email + " not registered."));
	}

	@Override
	public List<User> getAllUsers() {
		return repository.findAll();
	}

}
