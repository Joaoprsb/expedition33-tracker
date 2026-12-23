package com.joaoprsb.expedition33tracker.repositories;

import com.joaoprsb.expedition33tracker.entities.Mimico;
import com.joaoprsb.expedition33tracker.enums.Ato;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MimicoRepository extends JpaRepository<Mimico, Long> {
    @Override
    @EntityGraph(attributePaths = "regiao")
    List<Mimico> findAll();

    @Override
    @EntityGraph(attributePaths = "regiao")
    Optional<Mimico> findById(Long id);

    @EntityGraph(attributePaths = "regiao")
    List<Mimico> findByRegiaoId(Long regiaoId);

    @EntityGraph(attributePaths = "regiao")
    List<Mimico> findByRegiaoAto(Ato ato);

    @EntityGraph(attributePaths = "regiao")
    List<Mimico> findByRegiaoIdAndRegiaoAto(Long regiaoId, Ato ato);

    boolean existsByRegiaoId(Long regiaoId);
    boolean existsByNomeIgnoreCaseAndRegiaoId(String nome, Long regiaoId);
    boolean existsByNomeIgnoreCaseAndRegiaoAndIdNot(String nome, Long regiaoId, Long id);
}
