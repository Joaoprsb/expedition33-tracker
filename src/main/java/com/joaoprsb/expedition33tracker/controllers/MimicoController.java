package com.joaoprsb.expedition33tracker.controllers;

import com.joaoprsb.expedition33tracker.entities.Mimico;
import com.joaoprsb.expedition33tracker.repositories.MimicoRepository;
import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener;
import org.springframework.http.HttpStatus;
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

    // GET /mimicos ou GET /mimicos?regiao=Spring Meadows
    @GetMapping
    public List<Mimico> listar(@RequestParam(required = false) String regiao) {
        if(regiao != null && !regiao.isBlank()) {
            return mimicoRepository.findByRegiaoIgnoreCase(regiao);
        }
        return mimicoRepository.findAll();
    }

    // GET /mimicos/1
    @GetMapping("{id}")
    public ResponseEntity<Mimico> buscarPorId(@PathVariable Long id) {
        return mimicoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /mimicos
    @PostMapping
    public ResponseEntity<Mimico> cadastrar(@RequestBody Mimico mimico) {
        Mimico salvo = mimicoRepository.save(mimico);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    // PUT /mimicos/1 (editar infos)
    @PutMapping("/{id}")
    public ResponseEntity<Mimico> atualizar(@PathVariable Long id, @RequestBody Mimico dadosAtualizados) {
        return mimicoRepository.findById(id)
                .map(mimico -> {
                    mimico.setNome(dadosAtualizados.getNome());
                    mimico.setRegiao(dadosAtualizados.getRegiao());
                    mimico.setColetado(dadosAtualizados.isColetado());
                    mimico.setAnotacoes(dadosAtualizados.getAnotacoes());
                    return ResponseEntity.ok(mimicoRepository.save(mimico));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // PATCH /mimicos/1/coletado (só altera a checkbox)
    @PatchMapping("/{id}/coletado")
    public ResponseEntity<Mimico> alternarColetado(@PathVariable Long id) {
        return mimicoRepository.findById(id)
                .map(mimico -> {
                    mimico.setColetado(!mimico.isColetado());
                    return ResponseEntity.ok(mimicoRepository.save(mimico));
                }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE /mimicos/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Mimico> deletar(@PathVariable Long id) {
        if (!mimicoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        mimicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
