package br.com.conviteaniversario.domain.model;

import java.time.OffsetDateTime;

public record ConfirmacaoPresenca(
        Long id, Long eventoId, String nome, String telefone, Integer quantidadePessoas,
        StatusConfirmacao status, OffsetDateTime criadoEm) {
}
