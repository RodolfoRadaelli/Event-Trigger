package com.practice.auditory.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import com.practice.auditory.service.EventService;
import com.practice.auditory.entity.Eventtype;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/events")
public class EventController {
	private final EventService eventService;

	public EventController(EventService eventService) {
		this.eventService = eventService;
	}

	@PostMapping("/createEvent")
	public ResponseEntity<String> createEvent() {
		eventService.sendEvent("Prueba de MVP", Eventtype.CREATE);
		return ResponseEntity.ok("Evento disparado correctamente.");
	}

	@PostMapping("/deleteEvent")
	public ResponseEntity<String> deleteEvent() {
		eventService.sendEvent("Prueba de MVP", Eventtype.DELETE);
		return ResponseEntity.ok("Evento disparado correctamente.");
	}

	@PostMapping("/updateEvent")
	public ResponseEntity<String> updateEvent() {
		eventService.sendEvent("Prueba de MVP", Eventtype.EDIT);
		return ResponseEntity.ok("Evento disparado correctamente.");
	}

}
