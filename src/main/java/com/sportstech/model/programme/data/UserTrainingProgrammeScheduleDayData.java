package com.sportstech.model.programme.data;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.programme.TrainingProgrammeScheduleDay;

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
@Table(name = "user_training_programme_schedule_day_data")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserTrainingProgrammeScheduleDayData extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "day_id")
	@JsonView(value = { Views.Base.class })
	private TrainingProgrammeScheduleDay day;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_training_prog_week_id", updatable = false, insertable = false)
	@JsonView(value = { Views.Base.class })
	private UserTrainingProgrammeScheduleWeekData weekData;

	@Column(name = "status")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private String status = "LOCKED";

	@Builder.Default
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "user_training_prog_day_id")
	@JsonView(value = { Views.Base.class })
	private List<UserTrainingProgrammeScheduleTimeSlotData> timeSlotData = new ArrayList<>();

	public boolean isCompleted() {
		return CollectionUtils.isEmpty(getTimeSlotData().stream()
				.filter(ts -> StringUtils.equals("COMPLETED", ts.getStatus())).collect(Collectors.toList()));
	}

}
