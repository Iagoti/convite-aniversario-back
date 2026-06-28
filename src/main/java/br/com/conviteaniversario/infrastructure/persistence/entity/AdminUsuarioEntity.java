package br.com.conviteaniversario.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "admin_usuario")
public class AdminUsuarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @Column(nullable = false)
    public String nome;
    @Column(nullable = false, unique = true)
    public String email;
    @Column(nullable = false)
    public String senha;
}
