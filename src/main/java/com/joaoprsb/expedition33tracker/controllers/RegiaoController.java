package com.joaoprsb.expedition33tracker.controllers;

import com.joaoprsb.expedition33tracker.dtos.RegiaoRequestDto;
import com.joaoprsb.expedition33tracker.dtos.RegiaoResponseDto;
import com.joaoprsb.expedition33tracker.enums.Ato;
import com.joaoprsb.expedition33tracker.services.RegiaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/regioes")
@RequiredArgsConstructor
public class RegiaoController {
    private final RegiaoService regiaoService;

    // GET /regioes | ?ato=ATO_1 | ?opcional=true
    @GetMapping
    public List<RegiaoResponseDto> listar(
            @RequestParam(required = false) Ato ato,
            @RequestParam(required = false) Boolean opcional
            ) {
        return regiaoService.listar(ato, opcional);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegiaoResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(regiaoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<RegiaoResponseDto> cadastrar(@Valid @RequestBody RegiaoRequestDto requestDto) {
        RegiaoResponseDto criada = regiaoService.cadastrar(requestDto);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(criada.id())
                .toUri();
        return ResponseEntity.created(location).body(criada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegiaoResponseDto> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody RegiaoRequestDto requestDto
    ) {
        return ResponseEntity.ok(regiaoService.atualizar(id, requestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        regiaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
