package com.sportstech.model.programme.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.common.BeanHandler;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.util.AuthUtil;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.common.Translation;
import com.sportstech.model.equipment.EquipmentCategory;
import com.sportstech.model.equipment.EquipmentSubcategory;
import com.sportstech.model.programme.TrainingProgrammeImage;
import com.sportstech.model.user.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToOne;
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
@Table(name = "training_programme_view")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class UserTrainingProgramme extends AuditEntity {

	@Id
	@Column(name = "id")
	@JsonView(value = { Views.Base.class })
	private Long id;

	@Column(name = "published")
	@JsonView(value = { Views.Base.class })
	private boolean published;

	@Column(name = "level")
	@JsonView(value = { Views.Base.class })
	private String level;

	@Column(name = "language")
	@JsonView(value = { Views.Base.class })
	private String supportedLanguage;

	@Column(name = "status")
	@JsonView(value = { Views.Base.class })
	private String status;

	@Builder.Default
	@OneToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "supported_equipment_subcategory_training_programme", joinColumns = {
			@JoinColumn(name = "training_programme_id", nullable = true, updatable = false, referencedColumnName = "programme_id") }, inverseJoinColumns = {
					@JoinColumn(name = "equipment_subcategory_id", nullable = true, updatable = false) })
	@JsonView(value = { Views.Base.class })
	private List<EquipmentSubcategory> subCategory = new ArrayList<>();

	@Builder.Default
	@OneToMany
	@JoinColumn(name = "user_training_programme_data_id")
	@OrderBy("week ASC")
	@JsonView(value = { Views.Base.class })
	private List<UserTrainingProgrammeWeek> schedule = new ArrayList<>();

	@Builder.Default
	@OneToMany
	@JoinTable(name = "training_programme_title_translation", joinColumns = {
			@JoinColumn(name = "training_programme_id", referencedColumnName = "programme_id") }, inverseJoinColumns = {
					@JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.Base.class })
	private List<Translation> titleTranslations = new ArrayList<>();

	@Builder.Default
	@OneToMany
	@JoinTable(name = "training_programme_description_translation", joinColumns = {
			@JoinColumn(name = "training_programme_id", referencedColumnName = "programme_id") }, inverseJoinColumns = {
					@JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.Base.class })
	private List<Translation> descriptionTranslations = new ArrayList<>();

	@Builder.Default
	@OneToMany
	@JoinColumn(name = "training_programme_id", referencedColumnName = "programme_id")
	@JsonView(value = { Views.Base.class })
	private List<TrainingProgrammeImage> imageList = new ArrayList<>();

	@ManyToOne
	@JoinColumn(name = "user_id")
	@JsonIgnore
	private User user;

	@Column(name = "programme_id")
	private Long trainingProgrammeId;

	@Builder.Default
	@Column(name = "discontinued")
	@JsonView(value = { Views.Base.class })
	private boolean discontinued = false;

	@Column(name = "replacement_id")
	@JsonView(value = { Views.Base.class })
	private Long replacementId;

	@Column(name = "type")
	@JsonView(value = { Views.Base.class })
	private String type;

	@Column(name = "is_week_feedback_pending")
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Boolean isWeekFeedbackPending = false;

	@Column(name = "pending_feedback_workout_id")
	@JsonView(value = { Views.Base.class })
	private Long pendingFeedbackWorkoutId;

	@Transient
	@JsonView(value = { Views.Base.class })
	private String title;

	@Transient
	@JsonView(value = { Views.Base.class })
	private String description;

	@Transient
	@JsonView(value = { Views.Base.class })
	private Map<String, TrainingProgrammeImage> images;

	@Transient
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Long totalWeeks = 0l;

	@Transient
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Long completedWeeks = 0l;

	@Transient
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Long totalDays = 0l;

	@Transient
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Long completedDays = 0l;

	@Transient
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Long totalWorkouts = 0l;

	@Transient
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Long completedWorkouts = 0l;

	@Transient
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Long activeWeek = 0l;

	@Transient
	@Builder.Default
	@JsonView(value = { Views.Base.class })
	private Long activeDay = 0l;

	@Transient
	@JsonView(value = { Views.Base.class })
	private EquipmentCategory category;

	public String getTitle() {
		AuthUtil authUtil = BeanHandler.getBean(AuthUtil.class);
		Translation translated = getTitleTranslations().stream()
				.filter(translation -> StringUtils.equals(translation.getLanguage(), authUtil.getLanguage())).findFirst()
				.orElse(new Translation());
		return translated.getText();
	}

	public String getDescription() {
		AuthUtil authUtil = BeanHandler.getBean(AuthUtil.class);
		Translation translated = getDescriptionTranslations().stream()
				.filter(translation -> StringUtils.equals(translation.getLanguage(), authUtil.getLanguage())).findFirst()
				.orElse(new Translation());
		return translated.getText();
	}

	public Map<String, TrainingProgrammeImage> getImages() {
		return getImageList().stream().collect(Collectors.toMap(TrainingProgrammeImage::getType, Function.identity()));
	}

	public EquipmentCategory getCategory() {
		return getSubCategory().stream().findFirst().map(EquipmentSubcategory::getCategory).orElse(null);
	}

}
