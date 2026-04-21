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
import com.maxwellluan.events.models.User;
import com.maxwellluan.events.services.ISessionService;

@RestController
@RequestMapping("/sessions")
public class SessionController {

	@Autowired
	private ISessionService service;
	
	@PostMapping
	public ResponseEntity<Session> addSession(@RequestBody Session session){
		Session obj = service.addSession(session);
		return ResponseEntity.ok().body(obj);
	}

	@GetMapping
	public ResponseEntity<List<Session>> getAll(){
		List<Session> sessions = service.getAllSessions();
		return ResponseEntity.ok().body(sessions);
	}
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<Session> getById(@PathVariable Integer id){
		Session session = service.getSessionById(id);
		return ResponseEntity.ok().body(session);
	}
	
	
}
