package com.joaoprsb.expedition33tracker.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "mimicos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Mimico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String regiao;

    @Column(nullable = false)
    private boolean coletado = false;

    @Column(columnDefinition = "TEXT")
    private String anotacoes;
}
