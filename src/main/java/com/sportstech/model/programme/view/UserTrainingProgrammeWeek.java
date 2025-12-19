package com.sportstech.model.programme.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.request.Patchable;
import com.sportstech.model.common.AuditEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "training_programme_week_view")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserTrainingProgrammeWeek extends AuditEntity {

	@Id
	@Column(name = "id")
	private Long id;

	@Builder.Default
	@OneToMany
	@JoinColumn(name = "user_training_prog_week_id")
	@OrderBy("day ASC")
	private List<UserTrainingProgrammeDay> days = new ArrayList<>();

	@JsonProperty("week")
	@Column(name = "week")
	@Patchable
	private Long week;

	@Column(name = "status")
	private String status;

	@Column(name = "week_id")
	private Long weekId;

	@Transient
	@JsonView(value = { Views.Base.class })
	private Long totalNumberOfWorkouts;

	@Transient
	@JsonView(value = { Views.Base.class })
	private Double totalDuration;

	@Transient
	@JsonView(value = { Views.Base.class })
	private Long totalMoveDuration;

	public Long getTotalNumberOfWorkouts() {
		return getDays().stream().filter(d -> d.getRestDay() != true).flatMap(d -> d.getTimeSlots().stream()).count();
	}

	public Long getTotalDuration() {
		List<UserTrainingProgrammeTimeSlot> timeSlots = getDays().stream().filter(day -> !day.getRestDay())
				.flatMap(day -> day.getTimeSlots().stream().filter(ts -> "WORKOUT".equals(ts.getActivityType())))
				.collect(Collectors.toList());

		Long durationInSeconds = timeSlots.stream().map(ts -> ts.getWorkout()).filter(Objects::nonNull)
				.map(workout -> workout.getDuration()).mapToLong(Long::longValue).sum();

		return durationInSeconds;
	}

	public Long getTotalMoveDuration() {
		List<UserTrainingProgrammeTimeSlot> timeSlots = getDays().stream().filter(day -> !day.getRestDay())
				.flatMap(day -> day.getTimeSlots().stream().filter(ts -> "WORKOUT".equals(ts.getActivityType())))
				.collect(Collectors.toList());

		Long totalMoveDurationInMinutes = timeSlots.stream().map(ts -> ts.getMoveWorkoutConfig()).filter(Objects::nonNull)
				.map(config -> config.getTotalDurationMin()).mapToLong(Long::longValue).sum();

		return totalMoveDurationInMinutes;
	}

}
