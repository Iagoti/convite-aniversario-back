package br.com.conviteaniversario.domain.model;

import java.util.List;

public record Evento(
        Long id, String nomeAniversariante, String idade, String dataEvento,
        String horario, String mensagem, String localFesta, String endereco,
        String linkMaps, String videoUrl, List<SugestaoPresente> sugestoes) {
}
