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
import com.maxwellluan.events.services.ISessionService;
import com.maxwellluan.events.services.ISubscriptionService;
import com.maxwellluan.events.services.IUserService;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

	@Autowired
	private ISubscriptionService service;
	
	@Autowired
	private IUserService userService;
	
	@Autowired
	private ISessionService sessionService;
	
	@PostMapping
	public ResponseEntity<Subscription> addSubscription(@RequestBody Subscription subscription){
		Subscription obj = service.addSubscription(subscription);
		return ResponseEntity.ok().body(obj);
	}
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<Subscription>> getByUser(@PathVariable Integer userId){
		User user = userService.getUserById(userId);
		List<Subscription> lista = service.getAllByUser(user);
		return ResponseEntity.ok().body(lista);
	}
	
	@GetMapping("/session/{sessionId}")
	public ResponseEntity<List<Subscription>> getBySession(@PathVariable Integer sessionId){
		Session session = sessionService.getSessionById(sessionId);
		List<Subscription> lista = service.getAllBySession(session);
		return ResponseEntity.ok().body(lista);
	}
	
}
