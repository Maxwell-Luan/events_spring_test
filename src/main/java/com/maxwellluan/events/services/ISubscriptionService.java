package com.maxwellluan.events.services;import java.util.List;

import com.maxwellluan.events.models.Session;
import com.maxwellluan.events.models.Subscription;
import com.maxwellluan.events.models.User;

public interface ISubscriptionService {

	public Subscription addSubscription(Subscription subscription);
	public List<Subscription> getAllByUser(User user);
	public List<Subscription> getAllBySession(Session session);
}
