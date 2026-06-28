package br.com.conviteaniversario.infrastructure.persistence.jpa;

import br.com.conviteaniversario.infrastructure.persistence.entity.ConfirmacaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConfirmacaoJpaRepository extends JpaRepository<ConfirmacaoEntity, Long> {
    List<ConfirmacaoEntity> findAllByOrderByCriadoEmDesc();
}
