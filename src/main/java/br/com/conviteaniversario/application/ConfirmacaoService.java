package br.com.conviteaniversario.application;

import br.com.conviteaniversario.domain.exception.RecursoNaoEncontradoException;
import br.com.conviteaniversario.domain.model.ConfirmacaoPresenca;
import br.com.conviteaniversario.domain.model.ResumoConfirmacoes;
import br.com.conviteaniversario.domain.model.StatusConfirmacao;
import br.com.conviteaniversario.domain.port.ConfirmacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class ConfirmacaoService {
    private final ConfirmacaoRepository repository;
    private final EventoService eventoService;

    public ConfirmacaoService(ConfirmacaoRepository repository, EventoService eventoService) {
        this.repository = repository;
        this.eventoService = eventoService;
    }

    @Transactional
    public ConfirmacaoPresenca confirmar(ConfirmacaoPresenca dados) {
        var evento = eventoService.buscarAtual();
        return repository.salvar(new ConfirmacaoPresenca(null, evento.id(), dados.nome().trim(),
                dados.telefone().trim(), dados.quantidadePessoas(), dados.observacao(),
                StatusConfirmacao.CONFIRMADO, OffsetDateTime.now()));
    }

    @Transactional(readOnly = true)
    public List<ConfirmacaoPresenca> listar() {
        return repository.listar();
    }

    @Transactional
    public ConfirmacaoPresenca cancelar(Long id) {
        var atual = repository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Confirmação não encontrada"));
        return repository.salvar(new ConfirmacaoPresenca(atual.id(), atual.eventoId(), atual.nome(),
                atual.telefone(), atual.quantidadePessoas(), atual.observacao(),
                StatusConfirmacao.CANCELADO, atual.criadoEm()));
    }

    @Transactional
    public void excluir(Long id) {
        if (repository.buscarPorId(id).isEmpty()) {
            throw new RecursoNaoEncontradoException("Confirmação não encontrada");
        }
        repository.excluir(id);
    }

    @Transactional(readOnly = true)
    public ResumoConfirmacoes resumo() {
        var lista = repository.listar();
        var confirmados = lista.stream().filter(c -> c.status() == StatusConfirmacao.CONFIRMADO).toList();
        return new ResumoConfirmacoes(confirmados.size(),
                confirmados.stream().mapToLong(ConfirmacaoPresenca::quantidadePessoas).sum(),
                lista.stream().filter(c -> c.status() == StatusConfirmacao.CANCELADO).count());
    }
}
