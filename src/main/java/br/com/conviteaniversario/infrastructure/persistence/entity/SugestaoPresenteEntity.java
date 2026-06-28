package br.com.conviteaniversario.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "sugestao_presente")
public class SugestaoPresenteEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "evento_id")
    public EventoEntity evento;
    @Column(nullable = false)
    public String titulo;
    @Column(nullable = false)
    public String descricao;
    @Column(nullable = false)
    public String icone;
}
