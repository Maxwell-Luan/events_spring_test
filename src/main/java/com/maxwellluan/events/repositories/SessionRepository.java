package com.maxwellluan.events.repositories;

import org.springframework.data.repository.ListCrudRepository;

import com.maxwellluan.events.models.Session;

public interface SessionRepository extends ListCrudRepository<Session, Integer>{

	
}
