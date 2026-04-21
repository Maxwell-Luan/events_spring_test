package com.maxwellluan.events.repositories;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

import com.maxwellluan.events.models.Session;
import com.maxwellluan.events.models.Subscription;
import com.maxwellluan.events.models.SubscriptionID;
import com.maxwellluan.events.models.User;

public interface SubscriptionRepository extends ListCrudRepository<Subscription, SubscriptionID>{

	public List<Subscription> findByIdUser(User user);
	public List<Subscription> findByIdSession(Session session);
}
