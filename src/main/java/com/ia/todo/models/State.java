package com.ia.todo.models;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("state")
public class State {

	@Id
	@Column("id_state")
	private Long idState;

	@Column("state_description")
	private String stateDescription;

	@Column("state_comment")
	private String stateComment;

	@Column("updated_at")
	private LocalDateTime updatedAt;

	@Column("created_at")
	private LocalDateTime createdAt;
}
