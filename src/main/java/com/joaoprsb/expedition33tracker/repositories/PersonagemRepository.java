package com.joaoprsb.expedition33tracker.repositories;

import com.joaoprsb.expedition33tracker.entities.Personagem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PersonagemRepository extends JpaRepository<Personagem, Long> {
    List<Personagem> findAllByOrderByNomeAsc();
    Optional<Personagem> findBySlugIgnoreCase(String slug);
}
