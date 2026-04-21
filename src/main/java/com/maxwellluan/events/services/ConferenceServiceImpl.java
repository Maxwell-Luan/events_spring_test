package com.maxwellluan.events.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maxwellluan.events.exceptions.ResourceNotFoundException;
import com.maxwellluan.events.models.Conference;
import com.maxwellluan.events.repositories.ConferenceRepository;

@Service
public class ConferenceServiceImpl implements IConferenceService{

	@Autowired
	private ConferenceRepository repository;
	
	@Override
	public Conference addConference(Conference conference) {
		return repository.save(conference);
	}

	@Override
	public Conference getConferenceById(Integer id) {
		return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Conference " + id + " inexistente."));
	}

	@Override
	public List<Conference> getAllConferences() {
		return repository.findAll();
	}

}
