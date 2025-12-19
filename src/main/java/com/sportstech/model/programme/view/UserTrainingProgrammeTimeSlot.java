package com.sportstech.model.programme.view;

import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.workout.Workout;
import com.sportstech.model.workout.move.MoveWorkoutConfig;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "training_programme_time_slot_view")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true)
public class UserTrainingProgrammeTimeSlot extends AuditEntity {

	@Id
	@Column(name = "id")
	private Long id;

	@JoinColumn(name = "activity_type", referencedColumnName = "value")
	private String activityType;

	@Column(name = "activity_order")
	private Long activityOrder;

	@ManyToOne
	@JoinColumn(name = "workout_id")
	private Workout workout;

	@Column(name = "status")
	private String status;

	@Column(name = "time_slot_id")
	private Long timeSlotId;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "move_workout_config_id", referencedColumnName = "id")
	private MoveWorkoutConfig moveWorkoutConfig;

}
