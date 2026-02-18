package com.sportstech.model.programme.data;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.programme.TrainingProgrammeScheduleTimeSlot;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_training_programme_schedule_time_slot_data")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserTrainingProgrammeScheduleTimeSlotData extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "time_slot_id")
	@JsonView(value = { Views.Base.class })
	private TrainingProgrammeScheduleTimeSlot timeSlot;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_training_prog_day_id", updatable = false, insertable = false)
	@JsonView(value = { Views.Base.class })
	private UserTrainingProgrammeScheduleDayData dayData;

	@Column(name = "workout_history_id")
	@JsonView(value = { Views.Base.class })
	private Long workoutHistoryId;

	@Column(name = "status")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private String status = "LOCKED";

	@Column(name = "workout_feedback_score")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Integer workouFeedbackScore = 0;

	@Builder.Default
	@Column(name = "adherence_percentage")
	@JsonView(value = { Views.Base.class })
	private Double adherencePercentage = 0.0;

}
