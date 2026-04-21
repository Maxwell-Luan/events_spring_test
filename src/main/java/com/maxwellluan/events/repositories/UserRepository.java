package com.maxwellluan.events.repositories;

import java.util.Optional;

import org.springframework.data.repository.ListCrudRepository;

import com.maxwellluan.events.models.User;

public interface UserRepository extends ListCrudRepository<User, Integer>{

	public Optional<User> findUserByEmail(String email);
}
