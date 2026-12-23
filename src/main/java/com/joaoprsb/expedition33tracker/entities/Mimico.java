package com.joaoprsb.expedition33tracker.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "mimicos",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_mimico_nome_regiao",
                columnNames = {"nome", "regiao_id"}
        )
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Mimico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            length = 100,
            nullable = false)
    private String nome;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "regiao_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_mimico_regiao")
    )
    private Regiao regiao;

    @Column(length = 200)
    private String pontoDeReferencia;

    @Column(columnDefinition = "TEXT")
    private String comoChegar;

    @Column(length = 150)
    private String recompensa;
}
