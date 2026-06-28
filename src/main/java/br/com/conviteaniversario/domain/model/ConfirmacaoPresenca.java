package br.com.conviteaniversario.domain.model;

import java.time.OffsetDateTime;

public record ConfirmacaoPresenca(
        Long id, Long eventoId, String nome, String telefone, Integer quantidadePessoas,
        String observacao, StatusConfirmacao status, OffsetDateTime criadoEm) {
}
