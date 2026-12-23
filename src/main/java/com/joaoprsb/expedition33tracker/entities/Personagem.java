package com.joaoprsb.expedition33tracker.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "personagens",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_personagem_nome", columnNames = "nome"),
                @UniqueConstraint(name = "uk_personagem_slug", columnNames = "slug")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Personagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String nome;

    @Column(nullable = false, length = 50)
    private String slug;

    @Column(length = 100)
    private String mecanicaPrincipal;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    @Column(length = 255)
    private String imagemUrl;


}
