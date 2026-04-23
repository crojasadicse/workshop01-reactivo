package com.ia.todo.mappers;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.ia.todo.dto.StateRequestDto;
import com.ia.todo.dto.StateResponseDto;
import com.ia.todo.models.State;

import lombok.experimental.UtilityClass;

@UtilityClass
public class StateMapper {
	public static final DateTimeFormatter format_response = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

	public static State toEntity(StateRequestDto dto) {
		if (dto == null) {
			return null;
		}
		return State.builder()
				.stateDescription(dto.getStateDescription())
				.stateComment(dto.getStateComment())
				.build();
	}

	public static StateResponseDto toDto(State entity) {
		if (entity == null) {
			return null;
		}

		return StateResponseDto.builder()
				.idState(entity.getIdState())
				.stateDescription(entity.getStateDescription())
				.stateComment(entity.getStateComment())
				.createdAt(format(entity.getCreatedAt()))
				.updatedAt(format(entity.getUpdatedAt()))
				.build();
	}

	private static String format(LocalDateTime value) {
		return value == null ? null : value.format(format_response);
	}
}
