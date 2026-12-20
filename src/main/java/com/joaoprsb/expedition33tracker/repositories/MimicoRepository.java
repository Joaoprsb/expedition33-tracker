package com.joaoprsb.expedition33tracker.repositories;

import com.joaoprsb.expedition33tracker.entities.Mimico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MimicoRepository extends JpaRepository<Mimico, Long> {
    List<Mimico> findByRegiaoIgnoreCase(String regiao);
    List<Mimico> findByColetado(boolean coletado);
    List<Mimico> findByRegiaoIgnoreCaseAndColetado(String regiao, boolean coletado);

    boolean existsByNomeIgnoreCaseAndRegiaoIgnoreCase(String nome, String regiao);
    boolean existsByNomeIgnoreCaseAndRegiaoIgnoreCaseAndIdNot(String nome, String regiao, Long id);
}
