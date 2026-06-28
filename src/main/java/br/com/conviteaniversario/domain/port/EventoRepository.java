package br.com.conviteaniversario.domain.port;

import br.com.conviteaniversario.domain.model.Evento;

import java.util.Optional;

public interface EventoRepository {
    Optional<Evento> buscarAtual();
    Evento salvar(Evento evento);
}
