package com.ia.todo.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

import com.ia.todo.models.State;

@Repository
public interface IStateRepository extends ReactiveCrudRepository<State, Long> {
}
