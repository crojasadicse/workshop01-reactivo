package com.ia.todo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ia.todo.dto.StateRequestDto;
import com.ia.todo.dto.StateResponseDto;
import com.ia.todo.mappers.StateMapper;
import com.ia.todo.service.IStateService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/states")
@RequiredArgsConstructor
public class StateController {

	private final IStateService service;

	@PostMapping
	public Mono<StateResponseDto> save(@RequestBody StateRequestDto requestDto) {
		return service.save(StateMapper.toEntity(requestDto))
				.map(StateMapper::toDto);
	}

	@PutMapping("/{id}")
	public Mono<StateResponseDto> update(@PathVariable Long id, @RequestBody StateRequestDto requestDto) {
		return service.update(id, StateMapper.toEntity(requestDto))
				.map(StateMapper::toDto);
	}

	@GetMapping("/{id}")
	public Mono<StateResponseDto> findById(@PathVariable Long id) {
		return service.findById(id)
				.map(StateMapper::toDto);
	}

	@DeleteMapping("/{id}")
	public Mono<StateResponseDto> delete(@PathVariable Long id) {
		return service.delete(id)
				.map(StateMapper::toDto);
	}
}
