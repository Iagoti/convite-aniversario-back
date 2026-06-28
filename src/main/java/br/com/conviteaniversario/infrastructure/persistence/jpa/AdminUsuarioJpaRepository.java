package br.com.conviteaniversario.infrastructure.persistence.jpa;

import br.com.conviteaniversario.infrastructure.persistence.entity.AdminUsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminUsuarioJpaRepository extends JpaRepository<AdminUsuarioEntity, Long> {
    Optional<AdminUsuarioEntity> findByEmailIgnoreCase(String email);
}
