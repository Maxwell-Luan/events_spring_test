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

import com.maxwellluan.events.models.Conference;
import com.maxwellluan.events.services.IConferenceService;

@RestController
@RequestMapping("/conferences")
public class ConferenceController {

	@Autowired
	private IConferenceService service;
	
	@PostMapping
	public ResponseEntity<Conference> addConference(@RequestBody Conference conference){
		Conference obj = service.addConference(conference);
		return ResponseEntity.ok().body(obj);
	}
	
	@GetMapping
	public ResponseEntity<List<Conference>> getAll(){
		List<Conference> conferences = service.getAllConferences();
		return ResponseEntity.ok().body(conferences);
	}
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<Conference> getById(@PathVariable Integer id){
		Conference conference = service.getConferenceById(id);
		return ResponseEntity.ok().body(conference);
	}
	
}
