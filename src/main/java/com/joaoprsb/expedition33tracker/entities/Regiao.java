package com.joaoprsb.expedition33tracker.entities;

import com.joaoprsb.expedition33tracker.enums.Ato;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "regioes",
        uniqueConstraints = @UniqueConstraint(name = "uk_regiao_nome", columnNames = "nome")
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Regiao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Ato ato;

    @Column(nullable = false)
    private boolean opcional = false;

    @Column(columnDefinition = "TEXT")
    private String descricao;
}
