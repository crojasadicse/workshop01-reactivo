package com.ia.todo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponseDto {
	private Long idTask;
	private String taskTitle;
	private String taskDescription;
	private Long idState;
	private Long userId;
	private String createdAt;
	private String updatedAt;
}
