package com.sportstech.model.programme;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.data.annotation.ReadOnlyProperty;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.common.BeanHandler;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.request.Patchable;
import com.sportstech.config.util.AuthUtil;
import com.sportstech.model.common.AuditEntity;
import com.sportstech.model.common.Translation;
import com.sportstech.model.equipment.EquipmentCategory;
import com.sportstech.model.equipment.EquipmentSubcategory;
import com.sportstech.model.programme.view.TrainingProgrammeStatsView;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "training_programme")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class TrainingProgramme extends AuditEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@JsonView(value = { Views.Base.class })
	private Long id;

	@Column(name = "published")
	@JsonView(value = { Views.CmsSummarized.class })
	@Patchable
	private boolean published;

	@Column(name = "level")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String level;

	@JsonView(value = { Views.Base.class })
	@Column(name = "language")
	@Patchable
	private String supportedLanguage;

	@Column(name = "total_number_of_weeks")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long totalNumberOfWeeks;

	@Builder.Default
	@OneToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "supported_equipment_subcategory_training_programme", joinColumns = {
			@JoinColumn(name = "training_programme_id", nullable = true, updatable = false) }, inverseJoinColumns = {
					@JoinColumn(name = "equipment_subcategory_id", nullable = true, updatable = false) })
	@JsonView(value = { Views.CmsSummarized.class })
	@Patchable
	private List<EquipmentSubcategory> subCategory = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "programme_id")
	@OrderBy("week ASC")
	@JsonView(value = { Views.AppDetailed.class, Views.CmsSummarized.class })
	@Patchable
	private List<TrainingProgrammeScheduleWeek> schedule = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL }, orphanRemoval = true)
	@JoinTable(name = "training_programme_title_translation", joinColumns = {
			@JoinColumn(name = "training_programme_id") }, inverseJoinColumns = { @JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.CmsSummarized.class })
	@Patchable
	private List<Translation> titleTranslations = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL }, orphanRemoval = true)
	@JoinTable(name = "training_programme_description_translation", joinColumns = {
			@JoinColumn(name = "training_programme_id") }, inverseJoinColumns = { @JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.CmsSummarized.class })
	@Patchable
	private List<Translation> descriptionTranslations = new ArrayList<>();

	@Builder.Default
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "training_programme_id")
	@JsonView(value = { Views.CmsSummarized.class })
	@Patchable
	private List<TrainingProgrammeImage> imageList = new ArrayList<>();

	@OneToOne
	@ReadOnlyProperty
	@JoinColumn(name = "id", referencedColumnName = "programme_id")
	@JsonView(value = { Views.CmsSummarized.class })
	private TrainingProgrammeStatsView trainingProgrammeStats;

	@Builder.Default
	@ElementCollection(fetch = FetchType.LAZY, targetClass = String.class)
	@CollectionTable(name = "training_programme_supported_content_access_type", joinColumns = @JoinColumn(name = "training_programme_id"))
	@Column(name = "content_access_type")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<String> contentAccessTypes = new ArrayList<>();

	@Builder.Default
	@Column(name = "content_access_level")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long contentAccessLevel = 0L;

	@Embedded
	@JsonView(value = { Views.CmsSummarized.class })
	private TrainingProgrammeAnalytics analytics;

	@Transient
	@JsonView(value = { Views.AppSummarized.class })
	private String title;

	@Transient
	@JsonView(value = { Views.AppSummarized.class })
	private String description;

	@Transient
	@JsonView(value = { Views.AppSummarized.class })
	private Map<String, TrainingProgrammeImage> images;

	@Transient
	@JsonView(value = { Views.AppSummarized.class })
	private Long totalNumberOfWorkouts;

	@Transient
	@JsonView(value = { Views.AppSummarized.class })
	private EquipmentCategory category;

	@Column(name = "status")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String status;

	@Column(name = "type")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String type;

	@Column(name = "user_id")
	@JsonView(value = { Views.Base.class })
	private Long userId;

	@Builder.Default
	@Column(name = "discontinued")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private boolean discontinued = false;

	@Column(name = "replacement_id")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private Long replacementId;
	
	@Column(name = "fitness_goal")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String fitnessGoal;
	
	@Column(name = "workout_per_week")
	@JsonView(value = { Views.Base.class })
	@Patchable
	private String workoutPerWeek;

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

	public Long getTotalNumberOfWorkouts() {
		return (long) getSchedule().stream().flatMap(s -> s.getDays().stream().filter(d -> d.getRestDay() != true)
				.map(d -> d.getTimeSlots().stream().filter(t -> t.getWorkout() != null))).count();
	}

	public EquipmentCategory getCategory() {
		EquipmentSubcategory subCategory = getSubCategory().stream().filter(Objects::nonNull).findFirst().orElse(null);
		return subCategory != null ? subCategory.getCategory() : null;
	}

}
