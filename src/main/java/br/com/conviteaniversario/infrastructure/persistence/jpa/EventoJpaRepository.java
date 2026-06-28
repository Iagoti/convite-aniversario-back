package br.com.conviteaniversario.infrastructure.persistence.jpa;

import br.com.conviteaniversario.infrastructure.persistence.entity.EventoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EventoJpaRepository extends JpaRepository<EventoEntity, Long> {
    Optional<EventoEntity> findFirstByOrderByIdAsc();
}
