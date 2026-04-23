package com.ia.todo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ia.todo.dto.TaskRequestDto;
import com.ia.todo.dto.TaskResponseDto;
import com.ia.todo.mappers.TaskMapper;
import com.ia.todo.service.ITaskService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

	private final ITaskService service;

	@PostMapping
	public Mono<TaskResponseDto> save(@RequestBody TaskRequestDto requestDto) {
		return service.save(TaskMapper.toEntity(requestDto))
				.map(TaskMapper::toDto);
	}

	@PutMapping("/{id}")
	public Mono<TaskResponseDto> update(@PathVariable Long id, @RequestBody TaskRequestDto requestDto) {
		return service.update(id, TaskMapper.toEntity(requestDto))
				.map(TaskMapper::toDto);
	}

	@GetMapping("/{id}")
	public Mono<TaskResponseDto> findById(@PathVariable Long id) {
		return service.findById(id)
				.map(TaskMapper::toDto);
	}

	@DeleteMapping("/{id}")
	public Mono<TaskResponseDto> delete(@PathVariable Long id) {
		return service.delete(id)
				.map(TaskMapper::toDto);
	}
}
