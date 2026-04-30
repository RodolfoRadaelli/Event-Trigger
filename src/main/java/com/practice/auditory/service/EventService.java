package com.practice.auditory.service;

import com.practice.auditory.entity.Eventtype;
import com.practice.auditory.entity.EventDto;

public interface EventService {
	void sendEvent(String description, Eventtype type);

	EventDto createMessage(String description, Eventtype type);
}
