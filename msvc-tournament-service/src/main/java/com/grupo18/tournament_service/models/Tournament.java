package com.grupo18.tournament_service.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "tournaments")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Tournament {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "tournament_id")
	private Long tournamentId;

	@NotBlank(message = "The tournament name cannot be empty")
	@Column(nullable = false, unique = true)
	private String name;

	@NotNull(message = "The game ID cannot be null")
	@Column(name = "game_id", nullable = false)
	private Long gameId;

	@NotNull(message = "The organizer ID cannot be null")
	@Column(name = "organizer_id", nullable = false)
	private Long organizerId;

	@NotNull(message = "The start date cannot be null")
	@Column(name = "start_date", nullable = false)
	private LocalDate startDate;

	@NotNull(message = "The end date cannot be null")
	@Column(name = "end_date", nullable = false)
	private LocalDate endDate;

	@NotBlank(message = "The tournament state cannot be empty")
	@Column(nullable = false)
	private String state;

	@jakarta.validation.constraints.Min(2)
	@Column(name = "max_participants", nullable = false, columnDefinition = "integer default 16")
	private Integer maxParticipants = 16;

	@Column(name = "registration_deadline")
	private Instant registrationDeadline;

	@Column(name = "close_previous_day")
	private Boolean closePreviousDay;

	@com.fasterxml.jackson.annotation.JsonProperty(
		access = com.fasterxml.jackson.annotation.JsonProperty.Access.READ_ONLY
	)
	private java.time.Instant archivedAt;

	@Transient
	@com.fasterxml.jackson.annotation.JsonProperty(
		access = com.fasterxml.jackson.annotation.JsonProperty.Access.WRITE_ONLY
	)
	private String banner;

	@com.fasterxml.jackson.annotation.JsonProperty(
		access = com.fasterxml.jackson.annotation.JsonProperty.Access.READ_ONLY
	)
	private Boolean hasBanner;

	@Embedded
	private Audit audit = new Audit();

	// API siempre expone un instante UTC; el cierre predeterminado es el inicio en Chile.
	public Instant getRegistrationDeadline() {
		ZoneId santiago = ZoneId.of("America/Santiago");
		if (Boolean.TRUE.equals(closePreviousDay) && startDate != null) {
			return startDate.minusDays(1).atTime(23, 50).atZone(santiago).toInstant();
		}
		if (registrationDeadline != null) {
			return registrationDeadline;
		}
		return startDate == null ? null : startDate.atStartOfDay(santiago).toInstant();
	}
}
