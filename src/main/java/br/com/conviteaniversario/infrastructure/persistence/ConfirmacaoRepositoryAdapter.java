package br.com.conviteaniversario.infrastructure.persistence;

import br.com.conviteaniversario.domain.model.ConfirmacaoPresenca;
import br.com.conviteaniversario.domain.port.ConfirmacaoRepository;
import br.com.conviteaniversario.infrastructure.persistence.entity.ConfirmacaoEntity;
import br.com.conviteaniversario.infrastructure.persistence.jpa.ConfirmacaoJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ConfirmacaoRepositoryAdapter implements ConfirmacaoRepository {
    private final ConfirmacaoJpaRepository repository;

    public ConfirmacaoRepositoryAdapter(ConfirmacaoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public ConfirmacaoPresenca salvar(ConfirmacaoPresenca domain) {
        var entity = new ConfirmacaoEntity();
        entity.id = domain.id();
        entity.eventoId = domain.eventoId();
        entity.nome = domain.nome();
        entity.telefone = domain.telefone();
        entity.quantidadePessoas = domain.quantidadePessoas();
        entity.observacao = domain.observacao();
        entity.status = domain.status();
        entity.criadoEm = domain.criadoEm();
        return toDomain(repository.save(entity));
    }

    @Override
    public List<ConfirmacaoPresenca> listar() {
        return repository.findAllByOrderByCriadoEmDesc().stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<ConfirmacaoPresenca> buscarPorId(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public void excluir(Long id) {
        repository.deleteById(id);
    }

    private ConfirmacaoPresenca toDomain(ConfirmacaoEntity entity) {
        return new ConfirmacaoPresenca(entity.id, entity.eventoId, entity.nome, entity.telefone,
                entity.quantidadePessoas, entity.observacao, entity.status, entity.criadoEm);
    }
}
