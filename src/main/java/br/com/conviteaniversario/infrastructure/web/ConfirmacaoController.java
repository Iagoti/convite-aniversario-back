package br.com.conviteaniversario.infrastructure.web;

import br.com.conviteaniversario.application.ConfirmacaoService;
import br.com.conviteaniversario.domain.model.ConfirmacaoPresenca;
import br.com.conviteaniversario.domain.model.ResumoConfirmacoes;
import br.com.conviteaniversario.infrastructure.web.dto.ConfirmacaoRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/confirmacoes")
public class ConfirmacaoController {
    private final ConfirmacaoService service;

    public ConfirmacaoController(ConfirmacaoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ConfirmacaoPresenca confirmar(@Valid @RequestBody ConfirmacaoRequest request) {
        return service.confirmar(new ConfirmacaoPresenca(null, null, request.nome(), request.telefone(),
                request.quantidadePessoas(), request.observacao(), null, null));
    }

    @GetMapping
    public List<ConfirmacaoPresenca> listar() {
        return service.listar();
    }

    @GetMapping("/resumo")
    public ResumoConfirmacoes resumo() {
        return service.resumo();
    }

    @PatchMapping("/{id}/cancelamento")
    public ConfirmacaoPresenca cancelar(@PathVariable Long id) {
        return service.cancelar(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
