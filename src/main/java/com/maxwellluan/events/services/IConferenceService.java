package com.maxwellluan.events.services;

import java.util.List;

import com.maxwellluan.events.models.Conference;

public interface IConferenceService {

	public Conference addConference(Conference conference);
	public Conference getConferenceById(Integer id);
	public List<Conference> getAllConferences();
}
