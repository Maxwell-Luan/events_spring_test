package com.maxwellluan.events.services;

import java.util.List;

import com.maxwellluan.events.models.Session;

public interface ISessionService {

	public Session addSession(Session session);
	public Session getSessionById(Integer id);
	public List<Session> getAllSessions();
}
