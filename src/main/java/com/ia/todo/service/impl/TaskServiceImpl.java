package com.ia.todo.service.impl;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.ia.todo.models.Task;
import com.ia.todo.repository.ITaskRepository;
import com.ia.todo.service.ITaskService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements ITaskService {

	private final ITaskRepository repository;

	@Override
	public Mono<Task> save(Task entity) {
		LocalDateTime now = LocalDateTime.now();
		entity.setCreatedAt(now);
		entity.setUpdatedAt(now);
		return repository.save(entity);
	}

	@Override
	public Mono<Task> update(Long id, Task entity) {
		return repository.findById(id)
				.switchIfEmpty(Mono.error(new NoSuchElementException("Task not found: " + id)))
				.flatMap(existing -> {
					BeanUtils.copyProperties(entity, existing, "idTask", "createdAt");
					existing.setUpdatedAt(LocalDateTime.now());
					return repository.save(existing);
				});
	}

	@Override
	public Mono<Task> findById(Long id) {
		return repository.findById(id);
	}

	@Override
	public Mono<Task> delete(Long id) {
		return repository.findById(id)
				.switchIfEmpty(Mono.error(new NoSuchElementException("Task not found: " + id)))
				.flatMap(existing -> repository.deleteById(id).thenReturn(existing));
	}
}
