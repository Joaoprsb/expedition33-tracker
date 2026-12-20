package com.joaoprsb.expedition33tracker.controllers;

import com.joaoprsb.expedition33tracker.dtos.MimicoRequestDto;
import com.joaoprsb.expedition33tracker.dtos.MimicoResponseDto;
import com.joaoprsb.expedition33tracker.services.MimicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/mimicos")
@RequiredArgsConstructor
public class MimicoController {
    private final MimicoService mimicoService;

    // GET /mimicos | ?regiao=Spring Meadows | ?coletado=false
    @GetMapping
    public List<MimicoResponseDto> listar(
            @RequestParam(required = false) String regiao,
            @RequestParam(required = false) Boolean coletado
    ) {
        return mimicoService.listar(regiao, coletado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MimicoResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(mimicoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<MimicoResponseDto> cadastar(@Valid @RequestBody MimicoRequestDto request) {
        MimicoResponseDto criado = mimicoService.cadastrar(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(criado.id())
                .toUri();
        return ResponseEntity.created(location).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MimicoResponseDto> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody MimicoRequestDto request
    ) {
        return ResponseEntity.ok(mimicoService.atualizar(id, request));
    }

    @PatchMapping("/{id}/coletado")
    public ResponseEntity<MimicoResponseDto> alternarColetado(@PathVariable Long id) {
        return ResponseEntity.ok(mimicoService.alternarColetado(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        mimicoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
