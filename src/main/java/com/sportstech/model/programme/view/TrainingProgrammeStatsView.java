package com.sportstech.model.programme.view;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "training_programme_stats_view")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TrainingProgrammeStatsView {

	@Id
	@Column(name = "programme_id")
	@JsonView(value = { Views.Base.class })
	private Long programmeId;

	@Column(name = "active_users")
	@JsonView(value = { Views.Base.class })
	private Long activeUsers;

	@Column(name = "unpublishable")
	@JsonView(value = { Views.Base.class })
	private boolean unpublishable;

}
