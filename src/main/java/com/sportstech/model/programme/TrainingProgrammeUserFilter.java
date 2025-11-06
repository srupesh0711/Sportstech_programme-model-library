package com.sportstech.model.programme;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.request.Patchable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "training_programme_user_filter")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TrainingProgrammeUserFilter {

	@Id
	@Column(name = "id")
	@JsonProperty("id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "fitness_goal")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String fitnessGoal;

	@Column(name = "workout_per_week")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String workoutPerWeek;

	@Column(name = "trainer_id")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long trainerId;

	@Column(name = "training_programme_id")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long trainingProgrammeId;

	@Column(name = "autoconfig_filter")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String autoconfigFilter;

	@Column(name = "workout_type_filter")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String workoutTypeFilter;

}
