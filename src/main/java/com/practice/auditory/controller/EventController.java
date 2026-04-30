package com.practice.auditory.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import com.practice.auditory.service.EventService;
import com.practice.auditory.entity.Eventtype;
import com.practice.auditory.entity.EventDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/api/events")
@Tag(name = "Event-Trigger", description = "Endpoints para crear los eventos que puede tener una base de datos.")
public class EventController {
	private final EventService eventService;

	public EventController(EventService eventService) {
		this.eventService = eventService;
	}

	@Operation(summary = "Crea un evento de creación.", description = "Crea un evento de creación y envia por RabbitMQ a auditor")
	@PostMapping("/createEvent")
	public ResponseEntity<String> createEvent() {
		eventService.sendEvent("Prueba de MVP", Eventtype.CREATE);
		return ResponseEntity.ok("Evento disparado correctamente.");
	}

	@Operation(summary = "Crea un evento de eliminación", description = "Crea un evento de eliminación y lo envia por rabbitMQ al auditor")
	@PostMapping("/deleteEvent")
	public ResponseEntity<String> deleteEvent() {
		eventService.sendEvent("Prueba de MVP", Eventtype.DELETE);
		return ResponseEntity.ok("Evento disparado correctamente.");
	}

	@Operation(summary = "Crea un evento de update.", description = "Crea un evento de actualización y lo envia por RabbitMQ al auditor")
	@PostMapping("/updateEvent")
	public ResponseEntity<String> updateEvent() {
		eventService.sendEvent("Prueba de MVP", Eventtype.EDIT);
		return ResponseEntity.ok("Evento disparado correctamente.");
	}

	@Operation(summary = "Crea un mensaje y lo devuelve", description = "Crea un mensaje y lo sirve por http")
	@GetMapping("/")
	public ResponseEntity<EventDto> getMessage() {
		EventDto mensaje = eventService.createMessage("prueba de MVP", Eventtype.EDIT);
		return ResponseEntity.ok(mensaje);
	}

}
