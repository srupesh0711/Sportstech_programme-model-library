package com.sportstech.model.programme.view;

import java.util.ArrayList;
import java.util.List;

import com.sportstech.model.common.AuditEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "training_programme_day_view")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true)
public class UserTrainingProgrammeDay extends AuditEntity {

	@Id
	@Column(name = "id")
	private Long id;

	@Builder.Default
	@OneToMany
	@JoinColumn(name = "user_training_prog_day_id")
	@OrderBy("activityOrder ASC")
	private List<UserTrainingProgrammeTimeSlot> timeSlots = new ArrayList<>();

	@Column(name = "day")
	private Long day;

	@Builder.Default
	@Column(name = "rest_day")
	private Boolean restDay = Boolean.FALSE;

	@Column(name = "status")
	private String status;

	@Column(name = "day_id")
	private Long dayId;

}
