package com.grupo18.team_service.repositories;

import com.grupo18.team_service.models.Team;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
	@org.springframework.data.jpa.repository.Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE)
	@org.springframework.data.jpa.repository.Query("select t from Team t where t.equipoId = :id")
	Optional<Team> findForUpdate(@org.springframework.data.repository.query.Param("id") Long id);

	@org.springframework.data.jpa.repository.Query(
		"select distinct t.equipoId from Team t join t.miembros m where m.usuarioId = :id order by t.equipoId"
	)
	List<Long> findIdsByMember(@org.springframework.data.repository.query.Param("id") Long id);

	Optional<Team> findByNombre(String nombre);
	List<Team> findByJuegoPrincipalId(Long juegoPrincipalId);
	List<Team> findByCapitanId(Long capitanId);
	List<Team> findByEstado(String estado);
}
