package br.com.conviteaniversario.domain.port;

import br.com.conviteaniversario.domain.model.ConfirmacaoPresenca;

import java.util.List;
import java.util.Optional;

public interface ConfirmacaoRepository {
    ConfirmacaoPresenca salvar(ConfirmacaoPresenca confirmacao);
    List<ConfirmacaoPresenca> listar();
    Optional<ConfirmacaoPresenca> buscarPorId(Long id);
    void excluir(Long id);
}
