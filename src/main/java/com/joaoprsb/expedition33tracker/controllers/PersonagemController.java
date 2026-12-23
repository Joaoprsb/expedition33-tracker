package com.joaoprsb.expedition33tracker.controllers;

import com.joaoprsb.expedition33tracker.dtos.PersonagemResponseDto;
import com.joaoprsb.expedition33tracker.services.PersonagemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/personagens")
@RequiredArgsConstructor
public class PersonagemController {
    private final PersonagemService personagemService;

    @GetMapping
    public List<PersonagemResponseDto> listarTodos() {
        return personagemService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonagemResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(personagemService.buscarPorId(id));
    }

    @GetMapping("/slug/{slug}")
    public ResponseEntity<PersonagemResponseDto> buscarPorSlug(@PathVariable String slug) {
        return ResponseEntity.ok(personagemService.buscarPorSlug(slug));
    }
}
