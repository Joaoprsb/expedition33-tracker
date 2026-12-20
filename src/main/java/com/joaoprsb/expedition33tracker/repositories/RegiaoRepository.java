package com.joaoprsb.expedition33tracker.repositories;

import com.joaoprsb.expedition33tracker.entities.Regiao;
import com.joaoprsb.expedition33tracker.enums.Ato;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegiaoRepository extends JpaRepository<Regiao, Long> {
    List<Regiao> findByAto(Ato ato);
    List<Regiao> findByOpcional(boolean opcional);
    List<Regiao> findByAtoAndOpcional(Ato ato, boolean opcional);

    boolean existsByNomeIgnoreCase(String nome);
    boolean existsByNomeIgnoreCaseAndIdNot(String nome, Long id);

    List<Regiao> id(Long id);

    List<Regiao> id(Long id);
}
