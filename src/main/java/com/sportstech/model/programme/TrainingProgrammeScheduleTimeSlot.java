package com.sportstech.model.programme;

import com.sportstech.config.request.Patchable;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.workout.Workout;
import com.sportstech.model.workout.move.MoveWorkoutConfig;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "training_programme_schedule_time_slot")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true)
public class TrainingProgrammeScheduleTimeSlot extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@JoinColumn(name = "activity_type", referencedColumnName = "value")
	@Patchable
	private String activityType;

	@Column(name = "activity_order")
	@Patchable
	private Long activityOrder;

	@ManyToOne
	@JoinColumn(name = "workout_id")
	@Patchable
	private Workout workout;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "move_workout_config_id", referencedColumnName = "id")
	private MoveWorkoutConfig moveWorkoutConfig;

}
