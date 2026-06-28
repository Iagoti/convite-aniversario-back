package br.com.conviteaniversario.application;

import br.com.conviteaniversario.domain.model.ConfirmacaoPresenca;
import br.com.conviteaniversario.domain.model.Evento;
import br.com.conviteaniversario.domain.model.StatusConfirmacao;
import br.com.conviteaniversario.domain.port.ConfirmacaoRepository;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ConfirmacaoServiceTest {
    private final ConfirmacaoRepository repository = mock(ConfirmacaoRepository.class);
    private final EventoService eventoService = mock(EventoService.class);
    private final ConfirmacaoService service = new ConfirmacaoService(repository, eventoService);

    @Test
    void deveCriarConfirmacaoVinculadaAoEventoAtual() {
        var evento = new Evento(1L, "Isabella", "1 ano", "18 de Julho", "16:00",
                "Mensagem", "Salão", "Rua", null, "video.mp4", List.of());
        var entrada = new ConfirmacaoPresenca(null, null, "  Maria  ", " 71999999999 ",
                2, null, null, null);
        when(eventoService.buscarAtual()).thenReturn(evento);
        when(repository.salvar(org.mockito.ArgumentMatchers.any())).thenAnswer(invocation -> invocation.getArgument(0));

        var resultado = service.confirmar(entrada);

        assertThat(resultado.eventoId()).isEqualTo(1L);
        assertThat(resultado.nome()).isEqualTo("Maria");
        assertThat(resultado.telefone()).isEqualTo("71999999999");
        assertThat(resultado.status()).isEqualTo(StatusConfirmacao.CONFIRMADO);
        assertThat(resultado.criadoEm()).isNotNull();
    }

    @Test
    void deveCalcularResumoConsiderandoApenasConfirmados() {
        when(repository.listar()).thenReturn(List.of(
                confirmacao(1L, 2, StatusConfirmacao.CONFIRMADO),
                confirmacao(2L, 3, StatusConfirmacao.CONFIRMADO),
                confirmacao(3L, 4, StatusConfirmacao.CANCELADO)));

        var resumo = service.resumo();

        assertThat(resumo.totalConfirmacoes()).isEqualTo(2);
        assertThat(resumo.totalPessoas()).isEqualTo(5);
        assertThat(resumo.cancelados()).isEqualTo(1);
    }

    private ConfirmacaoPresenca confirmacao(Long id, int pessoas, StatusConfirmacao status) {
        return new ConfirmacaoPresenca(id, 1L, "Convidado", "71999999999",
                pessoas, null, status, OffsetDateTime.now());
    }
}
