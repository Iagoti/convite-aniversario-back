package br.com.conviteaniversario.infrastructure.persistence.entity;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "evento")
public class EventoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @Column(name = "nome_aniversariante", nullable = false)
    public String nomeAniversariante;
    @Column(nullable = false)
    public String idade;
    @Column(name = "data_evento", nullable = false)
    public String dataEvento;
    @Column(nullable = false)
    public String horario;
    @Column(nullable = false)
    public String mensagem;
    @Column(name = "local_festa", nullable = false)
    public String localFesta;
    @Column(nullable = false)
    public String endereco;
    @Column(name = "link_maps")
    public String linkMaps;
    @Column(name = "video_url", nullable = false)
    public String videoUrl;
    @Column(name = "criado_em", nullable = false, insertable = false, updatable = false)
    public OffsetDateTime criadoEm;
    @Column(name = "atualizado_em", nullable = false)
    public OffsetDateTime atualizadoEm;
    @OneToMany(mappedBy = "evento", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id")
    public List<SugestaoPresenteEntity> sugestoes = new ArrayList<>();
}
