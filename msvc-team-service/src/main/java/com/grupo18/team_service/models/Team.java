package com.grupo18.team_service.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "equipos")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Team {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "equipo_id")
	private Long equipoId;

	@NotBlank(message = "El campo nombre no puede ser vacio")
	@Column(nullable = false, unique = true)
	private String nombre;

	@NotNull(message = "El campo capitan no puede ser nulo")
	@Column(name = "capitan_id", nullable = false)
	private Long capitanId;

	@NotNull(message = "El campo juego principal no puede ser nulo")
	@Column(name = "juego_principal_id", nullable = false)
	private Long juegoPrincipalId;

	@NotBlank(message = "El campo estado no puede ser vacio")
	@Column(nullable = false)
	private String estado;

	@Version
	@Column(nullable = false, columnDefinition = "bigint default 0")
	@com.fasterxml.jackson.annotation.JsonProperty(
		access = com.fasterxml.jackson.annotation.JsonProperty.Access.READ_ONLY
	)
	private long revision;

	@Transient
	@com.fasterxml.jackson.annotation.JsonProperty(
		access = com.fasterxml.jackson.annotation.JsonProperty.Access.WRITE_ONLY
	)
	private Long expectedRevision;

	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
	@JoinColumn(name = "equipo_id")
	private List<MemberTeam> miembros = new ArrayList<>();

	@com.fasterxml.jackson.annotation.JsonProperty(
		access = com.fasterxml.jackson.annotation.JsonProperty.Access.READ_ONLY
	)
	private java.time.Instant archivedAt;

	@jakarta.validation.constraints.Size(max = 349553, message = "La foto no puede superar 256 KB")
	@jakarta.validation.constraints.Pattern(
		regexp = "^(?:data:image/(?:png|jpeg|webp);base64,[A-Za-z0-9+/]+={0,2})?$",
		message = "La foto debe ser PNG, JPEG o WebP"
	)
	@Column(columnDefinition = "text")
	private String photo;

	@Embedded
	private Audit audit = new Audit();
}
