package com.sportstech.model.programme.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TrainingProgrammeChallengeGoalEventData {

	private Long trainingProgrammeId;

	private Long userTrainingDataId;

	private Long userId;

}
