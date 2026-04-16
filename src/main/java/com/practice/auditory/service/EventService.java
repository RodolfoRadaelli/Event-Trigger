package com.practice.auditory.service;

import com.practice.auditory.entity.Eventtype;

public interface EventService {
	void sendEvent(String description, Eventtype type);
}
