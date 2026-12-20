package com.joaoprsb.expedition33tracker.controllers;

import com.joaoprsb.expedition33tracker.entities.Mimico;
import com.joaoprsb.expedition33tracker.repositories.MimicoRepository;
import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class MimicoController {
    private final MimicoRepository mimicoRepository;
    private final RepositoryMethodInvocationListener repositoryMethodInvocationListener;

    public MimicoController(MimicoRepository mimicoRepository, RepositoryMethodInvocationListener repositoryMethodInvocationListener) {
        this.mimicoRepository = mimicoRepository;
        this.repositoryMethodInvocationListener = repositoryMethodInvocationListener;
    }

    @GetMapping
    public List<Mimico> listarTodos() {
        return mimicoRepository.findAll();
    }


    public Mimico cadastrar(@RequestBody Mimico mimico) {
        return mimicoRepository.save(mimico);
    }

    @PatchMapping("/{id}/coletado")
    public ResponseEntity<Mimico> alternarColetado(@PathVariable Long id) {
        return mimicoRepository.findById(id)
                .map(mimico -> {
                    mimico.setColetado(!mimico.isColetado());
                    return ResponseEntity.ok(mimicoRepository.save(mimico));
                }).orElse(ResponseEntity.notFound().build());
    }

}
