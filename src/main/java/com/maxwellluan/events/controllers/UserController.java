package com.maxwellluan.events.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maxwellluan.events.models.Session;
import com.maxwellluan.events.models.Subscription;
import com.maxwellluan.events.models.User;
import com.maxwellluan.events.services.IUserService;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private IUserService service;
	
	@PostMapping
	public ResponseEntity<User> addUser(@RequestBody User user){
		User obj = service.addUser(user);
		return ResponseEntity.ok().body(obj);
	}

	@GetMapping
	public ResponseEntity<List<User>> getAll(){
		List<User> usuarios = service.getAllUsers();
		return ResponseEntity.ok().body(usuarios);
	}
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<User> getById(@PathVariable Integer id){
		User user = service.getUserById(id);
		return ResponseEntity.ok().body(user);
	}
	
	@GetMapping(value = "/email/{email}")
	public ResponseEntity<User> getByEmail(@PathVariable String email){
		User user = service.getUserByEmail(email);
		return ResponseEntity.ok().body(user);
	}
	
}
