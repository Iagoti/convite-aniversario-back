package br.com.conviteaniversario.infrastructure.web;

import br.com.conviteaniversario.application.EventoService;
import br.com.conviteaniversario.domain.model.Evento;
import br.com.conviteaniversario.infrastructure.web.dto.EventoRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {
    private final EventoService service;

    public EventoController(EventoService service) {
        this.service = service;
    }

    @GetMapping("/atual")
    public Evento buscarAtual() {
        return service.buscarAtual();
    }

    @PutMapping("/atual")
    public Evento atualizar(@Valid @RequestBody EventoRequest request) {
        return service.atualizar(new Evento(null, request.nomeAniversariante(), request.idade(),
                request.dataEvento(), request.horario(), request.mensagem(), request.localFesta(),
                request.endereco(), request.linkMaps(), request.videoUrl(), null));
    }
}
