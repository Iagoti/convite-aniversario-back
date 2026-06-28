package br.com.conviteaniversario.infrastructure.persistence;

import br.com.conviteaniversario.domain.model.Evento;
import br.com.conviteaniversario.domain.model.SugestaoPresente;
import br.com.conviteaniversario.domain.port.EventoRepository;
import br.com.conviteaniversario.infrastructure.persistence.entity.EventoEntity;
import br.com.conviteaniversario.infrastructure.persistence.jpa.EventoJpaRepository;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.Optional;

@Repository
public class EventoRepositoryAdapter implements EventoRepository {
    private final EventoJpaRepository repository;

    public EventoRepositoryAdapter(EventoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Evento> buscarAtual() {
        return repository.findFirstByOrderByIdAsc().map(this::toDomain);
    }

    @Override
    public Evento salvar(Evento evento) {
        var entity = repository.findById(evento.id()).orElseThrow();
        entity.nomeAniversariante = evento.nomeAniversariante();
        entity.idade = evento.idade();
        entity.dataEvento = evento.dataEvento();
        entity.horario = evento.horario();
        entity.mensagem = evento.mensagem();
        entity.localFesta = evento.localFesta();
        entity.endereco = evento.endereco();
        entity.linkMaps = evento.linkMaps();
        entity.videoUrl = evento.videoUrl();
        entity.atualizadoEm = OffsetDateTime.now();
        return toDomain(repository.save(entity));
    }

    private Evento toDomain(EventoEntity entity) {
        var sugestoes = entity.sugestoes.stream()
                .map(s -> new SugestaoPresente(s.id, s.titulo, s.descricao, s.icone)).toList();
        return new Evento(entity.id, entity.nomeAniversariante, entity.idade, entity.dataEvento,
                entity.horario, entity.mensagem, entity.localFesta, entity.endereco,
                entity.linkMaps, entity.videoUrl, sugestoes);
    }
}
