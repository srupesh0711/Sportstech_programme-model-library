package com.sportstech.model.programme;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.request.Patchable;
import com.sportstech.model.common.AuditEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
@Table(name = "training_programme_schedule_week")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class TrainingProgrammeScheduleWeek extends AuditEntity {

	@Id
	@Column(name = "id")
	@JsonProperty("id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Builder.Default
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "week_id")
	@OrderBy("day ASC")
	@Patchable
	@JsonView(value = { Views.Base.class })
	private List<TrainingProgrammeScheduleDay> days = new ArrayList<>();

	@JsonProperty("week")
	@Column(name = "week")
	@Patchable
	@JsonView(value = { Views.Base.class })
	private Long week;

	@Transient
	@JsonView(value = { Views.Base.class })
	private Long totalNumberOfWorkouts;

	@Transient
	@JsonView(value = { Views.Base.class })
	private Double totalDuration;

	@Column(name = "recommended_session")
	@Builder.Default
	private Integer recommendedSession = 0;

	@Column(name = "recommended_duration")
	@Builder.Default
	private Integer recommendedDuration = 0;

	public Long getTotalNumberOfWorkouts() {
		return getDays().stream().filter(d -> d.getRestDay() != true && Objects.nonNull(d))
				.flatMap(d -> d.getTimeSlots().stream()).count();
	}

	public Long getTotalDuration() {
		List<TrainingProgrammeScheduleTimeSlot> timeSlots = getDays().stream()
				.filter(day -> !day.getRestDay() && Objects.nonNull(day)).flatMap(day -> day.getTimeSlots().stream()
						.filter(ts -> "WORKOUT".equals(ts.getActivityType()) && Objects.nonNull(ts)))
				.collect(Collectors.toList());

		Long durationInSeconds = timeSlots.stream().filter(Objects::nonNull).map(ts -> ts.getWorkout())
				.filter(Objects::nonNull).map(workout -> workout.getDuration()).mapToLong(Long::longValue).sum();

		return durationInSeconds;
	}

}
