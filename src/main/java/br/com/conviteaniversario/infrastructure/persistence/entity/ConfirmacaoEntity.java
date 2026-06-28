package br.com.conviteaniversario.infrastructure.persistence.entity;

import br.com.conviteaniversario.domain.model.StatusConfirmacao;
import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "confirmacao_presenca")
public class ConfirmacaoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @Column(name = "evento_id", nullable = false)
    public Long eventoId;
    @Column(nullable = false)
    public String nome;
    @Column(nullable = false)
    public String telefone;
    @Column(name = "quantidade_pessoas", nullable = false)
    public Integer quantidadePessoas;
    public String observacao;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public StatusConfirmacao status;
    @Column(name = "criado_em", nullable = false)
    public OffsetDateTime criadoEm;
}
