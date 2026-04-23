package com.ia.todo.mappers;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.ia.todo.dto.TaskRequestDto;
import com.ia.todo.dto.TaskResponseDto;
import com.ia.todo.models.Task;

import lombok.experimental.UtilityClass;

@UtilityClass
public class TaskMapper {
	public static final DateTimeFormatter format_response = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

	public static Task toEntity(TaskRequestDto dto) {
		if (dto == null) {
			return null;
		}

		return Task.builder()
				.taskTitle(dto.getTaskTitle())
				.taskDescription(dto.getTaskDescription())
				.idState(dto.getIdState())
				.userId(dto.getUserId())
				.build();
	}

	public static TaskResponseDto toDto(Task entity) {
		if (entity == null) {
			return null;
		}

		return TaskResponseDto.builder()
				.idTask(entity.getIdTask())
				.taskTitle(entity.getTaskTitle())
				.taskDescription(entity.getTaskDescription())
				.idState(entity.getIdState())
				.userId(entity.getUserId())
				.createdAt(format(entity.getCreatedAt()))
				.updatedAt(format(entity.getUpdatedAt()))
				.build();
	}

	private static String format(LocalDateTime value) {
		return value == null ? null : value.format(format_response);
	}
}
