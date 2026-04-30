package com.practice.auditory.service;

import com.practice.auditory.entity.EventDto;
import com.practice.auditory.entity.Eventtype;
import java.util.UUID;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

@Service
public class EventServiceImpl implements EventService {
	private final RabbitTemplate rabbitTemplate;

	public EventServiceImpl(RabbitTemplate rabbitTemplate) {
		this.rabbitTemplate = rabbitTemplate;
	}

	@Override
	public void sendEvent(String description, Eventtype type) {
		EventDto event = EventDto.builder()
				.id(UUID.randomUUID().toString())
				.type(type)
				.description(description)
				.date(LocalDateTime.now().toString())
				.build();

		rabbitTemplate.convertAndSend("audit.exchange", "audit.routing.key", event);
		System.out.println("Evento: " + event.getId() + event.getDescription());
	}

	@Override
	public EventDto createMessage(String description, Eventtype type) {
		EventDto event = EventDto.builder()
				.id(UUID.randomUUID().toString())
				.type(type)
				.description(description)
				.date(LocalDateTime.now().toString())
				.build();

		return event;
	}
}
