package com.ia.todo.service.impl;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.ia.todo.models.State;
import com.ia.todo.repository.IStateRepository;
import com.ia.todo.service.IStateService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class StateServiceImpl implements IStateService {

	private final IStateRepository repository;

	@Override
	public Mono<State> save(State entity) {
		LocalDateTime now = LocalDateTime.now();
		entity.setCreatedAt(now);
		entity.setUpdatedAt(now);
		return repository.save(entity);
	}

	@Override
	public Mono<State> update(Long id, State entity) {
		return repository.findById(id)
				.switchIfEmpty(Mono.error(new NoSuchElementException("State not found: " + id)))
				.flatMap(existing -> {
					BeanUtils.copyProperties(entity, existing, "idState", "createdAt");
					existing.setUpdatedAt(LocalDateTime.now());
					return repository.save(existing);
				});
	}

	@Override
	public Mono<State> findById(Long id) {
		return repository.findById(id);
	}

	@Override
	public Mono<State> delete(Long id) {
		return repository.findById(id)
				.switchIfEmpty(Mono.error(new NoSuchElementException("State not found: " + id)))
				.flatMap(existing -> repository.deleteById(id).thenReturn(existing));
	}
}
