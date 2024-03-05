package com.sportstech.model.programme;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TrainingProgrammeAnalytics {

	@Column(name = "started_count")
	@Builder.Default
	@JsonView(value = { Views.CmsSummarized.class })
	private Long startedCount = 0L;

	@Column(name = "completed_count")
	@Builder.Default
	@JsonView(value = { Views.CmsSummarized.class })
	private Long completedCount = 0L;

	@Column(name = "cancelled_count")
	@Builder.Default
	@JsonView(value = { Views.CmsSummarized.class })
	private Long cancelledCount = 0L;

	@JsonView(value = { Views.CmsSummarized.class })
	private Long getActiveCount() {
		return startedCount - (completedCount + cancelledCount);
	}

}
