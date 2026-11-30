package com.grupo18.tournament_service.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tournament_banners")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TournamentBanner {

	@Id
	private Long tournamentId;

	@Column(nullable = false)
	private String contentType;

	@Column(nullable = false, columnDefinition = "text")
	private String contentBase64;

	public TournamentBanner(Long tournamentId, String contentType, String contentBase64) {
		this.tournamentId = tournamentId;
		this.contentType = contentType;
		this.contentBase64 = contentBase64;
	}
}
