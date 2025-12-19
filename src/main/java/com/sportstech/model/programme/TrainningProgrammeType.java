package com.sportstech.model.programme;

import com.fasterxml.jackson.annotation.JsonView;
import com.sportstech.config.jsonview.Views;
import com.sportstech.config.request.Patchable;
import com.sportstech.model.common.Translation;
import com.sportstech.model.common.enums.BaseEnum;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "training_programme_type")
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class TrainningProgrammeType extends BaseEnum {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	@JsonView(value = { Views.Base.class })
	private Long id;

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL })
	@JoinTable(name = "training_programme_type_display_name_translation", joinColumns = {
			@JoinColumn(name = "training_programme_type_id") }, inverseJoinColumns = { @JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<Translation> displayNameTranslations = new ArrayList<Translation>();

	@Builder.Default
	@OneToMany(cascade = { CascadeType.ALL })
	@JoinTable(name = "training_programme_type_description_translation", joinColumns = {
			@JoinColumn(name = "training_programme_type_id") }, inverseJoinColumns = { @JoinColumn(name = "translation_id") })
	@JsonView(value = { Views.Base.class })
	@Patchable
	private List<Translation> descriptionTranslations = new ArrayList<Translation>();

}
