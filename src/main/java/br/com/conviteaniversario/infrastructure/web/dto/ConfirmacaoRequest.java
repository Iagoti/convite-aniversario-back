package br.com.conviteaniversario.infrastructure.web.dto;

import jakarta.validation.constraints.*;

public record ConfirmacaoRequest(
        @NotBlank @Size(max = 150) String nome,
        @NotBlank @Size(max = 20) String telefone,
        @NotNull @Min(1) @Max(20) Integer quantidadePessoas,
        @Size(max = 500) String observacao) {
}
