package com.maxwellluan.events.repositories;

import org.springframework.data.repository.ListCrudRepository;

import com.maxwellluan.events.models.Conference;

public interface ConferenceRepository extends ListCrudRepository<Conference, Integer>{

	
}
