package com.maxwellluan.events.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maxwellluan.events.models.Session;
import com.maxwellluan.events.models.Subscription;
import com.maxwellluan.events.models.User;
import com.maxwellluan.events.repositories.SubscriptionRepository;

@Service
public class SubscriptionServiceImpl implements ISubscriptionService{

	@Autowired
	private SubscriptionRepository repository;
	
	@Override
	public Subscription addSubscription(Subscription subscription) {
		subscription.setCreatedAt(LocalDateTime.now());
		subscription.setUniqueID(UUID.randomUUID().toString());
		return repository.save(subscription);
	}

	@Override
	public List<Subscription> getAllByUser(User user) {
		return repository.findByIdUser(user);
	}

	@Override
	public List<Subscription> getAllBySession(Session session) {
		return repository.findByIdSession(session);
	}

}
