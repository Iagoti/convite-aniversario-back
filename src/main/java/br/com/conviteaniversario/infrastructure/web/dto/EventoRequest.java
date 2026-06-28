package br.com.conviteaniversario.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EventoRequest(
        @NotBlank @Size(max = 100) String nomeAniversariante,
        @NotBlank @Size(max = 50) String idade,
        @NotBlank @Size(max = 100) String dataEvento,
        @NotBlank @Size(max = 50) String horario,
        @NotBlank String mensagem,
        @NotBlank @Size(max = 255) String localFesta,
        @NotBlank String endereco,
        String linkMaps,
        @NotBlank String videoUrl) {
}
