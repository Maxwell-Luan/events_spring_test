package com.maxwellluan.events.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maxwellluan.events.exceptions.ResourceNotFoundException;
import com.maxwellluan.events.models.Session;
import com.maxwellluan.events.repositories.SessionRepository;

@Service
public class SessionServiceImpl implements ISessionService {

	@Autowired
	private SessionRepository repository;
	
	@Override
	public Session addSession(Session session) {
		return repository.save(session);
	}

	@Override
	public Session getSessionById(Integer id) {
		return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Session " + id + " not exists"));
	}

	@Override
	public List<Session> getAllSessions() {
		return repository.findAll();
	}

}
