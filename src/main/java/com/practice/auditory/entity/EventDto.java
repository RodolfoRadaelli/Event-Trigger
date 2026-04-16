package com.practice.auditory.entity;

import lombok.Data;
import lombok.Builder;

@Data
@Builder

public class EventDto {
	private String id;
	private Eventtype type;
	private String description;
	private String date;
}
