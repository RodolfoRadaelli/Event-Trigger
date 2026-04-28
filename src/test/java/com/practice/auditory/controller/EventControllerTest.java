package com.practice.auditory.controller;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import com.practice.auditory.service.EventService;
import com.practice.auditory.entity.Eventtype;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EventController.class)
public class EventControllerTest {
	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private EventService eventService;

	@Test
	@DisplayName("Debería retornar 200 cuando el evento de creación se dispara.")
	void shouldReturnOkOnCreateEvent() throws Exception {
		mockMvc.perform(post("/api/events/createEvent"))
				.andExpect(status().isOk())
				.andExpect(content().string("Evento disparado correctamente."));

		verify(eventService, times(1)).sendEvent("Prueba de MVP", Eventtype.CREATE);
	}

	@Test
	@DisplayName("Debería retornar 200 cuando el evento de eliminación se dispara.")
	void shouldReturnOkOnDeleteEvent() throws Exception {
		mockMvc.perform(post("/api/events/deleteEvent"))
				.andExpect(status().isOk())
				.andExpect(content().string("Evento disparado correctamente."));

		verify(eventService, times(1)).sendEvent("Prueba de MVP", Eventtype.DELETE);
	}

	@Test
	@DisplayName("Deberia retornar 200 cuando el evento de actualización se dispara.")
	void shouldReturnOkOnUpdateEvent() throws Exception {
		mockMvc.perform(post("/api/events/updateEvent"))
				.andExpect(status().isOk())
				.andExpect(content().string("Evento disparado correctamente."));

		verify(eventService, times(1)).sendEvent("Prueba de MVP", Eventtype.EDIT);
	}
}
