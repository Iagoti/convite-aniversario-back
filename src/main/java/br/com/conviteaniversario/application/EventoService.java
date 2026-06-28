package br.com.conviteaniversario.application;

import br.com.conviteaniversario.domain.exception.RecursoNaoEncontradoException;
import br.com.conviteaniversario.domain.model.Evento;
import br.com.conviteaniversario.domain.port.EventoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EventoService {
    private final EventoRepository repository;

    public EventoService(EventoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public Evento buscarAtual() {
        return repository.buscarAtual()
                .orElseThrow(() -> new RecursoNaoEncontradoException("Evento não encontrado"));
    }

    @Transactional
    public Evento atualizar(Evento dados) {
        var atual = buscarAtual();
        return repository.salvar(new Evento(
                atual.id(), dados.nomeAniversariante(), dados.idade(), dados.dataEvento(),
                dados.horario(), dados.mensagem(), dados.localFesta(), dados.endereco(),
                dados.linkMaps(), dados.videoUrl(), atual.sugestoes()));
    }
}
