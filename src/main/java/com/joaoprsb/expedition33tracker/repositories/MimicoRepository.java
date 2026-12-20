package com.joaoprsb.expedition33tracker.repositories;

import com.joaoprsb.expedition33tracker.entities.Mimico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MimicoRepository extends JpaRepository<Mimico, Long> {
    List<Mimico> findByRegiaoIgnoreCase(String regiao);
}
