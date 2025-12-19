package com.sportstech.model.programme.data;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.programme.TrainingProgramme;
import com.sportstech.model.user.User;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_training_programme_data")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserTrainingProgrammeData extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "programme_id")
	@JsonView(value = { Views.Base.class })
	private TrainingProgramme programme;

	@ManyToOne
	@JoinColumn(name = "user_id")
	@JsonView(value = { Views.Base.class })
	private User user;

	@Column(name = "status")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private String status = "ACTIVE";

	@Column(name = "cancellation_reason")
	@JsonView(value = { Views.Base.class })
	private String cancellationReason;

	@Column(name = "cancellation_feedback")
	@JsonView(value = { Views.Base.class })
	private String cancellationFeedback;

	@Column(name = "feedback_experience")
	@JsonView(value = { Views.Base.class })
	private String feedbackExperience;

	@Column(name = "feedback_intensity")
	@JsonView(value = { Views.Base.class })
	private String feedbackIntensity;

	@Column(name = "feedback_motivation")
	@JsonView(value = { Views.Base.class })
	private String feedbackMotivation;

	@Column(name = "is_week_feedback_pending")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Boolean isWeekFeedbackPending = false;

	@Column(name = "pending_feedback_workout_id")
	@JsonView(value = { Views.Base.class })
	private Long pendingFeedbackWorkoutId;

	@Column(name = "total_workouts")
	@JsonView(value = { Views.Base.class })
	@Builder.Default
	private Integer totalWorkouts = 0;

	@Column(name = "avg_score")
	@JsonView(value = { Views.Base.class })
	@Builder.Default
	private Double avgScore = 0d;

	@Builder.Default
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "user_training_programme_data_id")
	@JsonView(value = { Views.Base.class })
	private List<UserTrainingProgrammeScheduleWeekData> weekData = new ArrayList<>();

	public boolean isCompleted() {
		return CollectionUtils.isEmpty(getWeekData().stream()
				.filter(week -> StringUtils.equals("COMPLETED", week.getStatus())).collect(Collectors.toList()));
	}

}
