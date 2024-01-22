package com.sportstech.model.programme;

import java.util.ArrayList;
import java.util.List;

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
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "training_programme_schedule_day")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(callSuper = true)
public class TrainingProgrammeScheduleDay extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Builder.Default
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "day_id")
	@OrderBy("activityOrder ASC")
	@Patchable
	@JsonView(value = { Views.Base.class })
	private List<TrainingProgrammeScheduleTimeSlot> timeSlots = new ArrayList<>();

	@Column(name = "day")
	@Patchable
	@JsonView(value = { Views.Base.class })
	private Long day;

	@Builder.Default
	@Column(name = "rest_day")
	@Patchable
	@JsonView(value = { Views.Base.class })
	private Boolean restDay = Boolean.FALSE;

}
