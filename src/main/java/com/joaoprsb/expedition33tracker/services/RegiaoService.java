package com.joaoprsb.expedition33tracker.services;

import com.joaoprsb.expedition33tracker.dtos.RegiaoRequestDto;
import com.joaoprsb.expedition33tracker.dtos.RegiaoResponseDto;
import com.joaoprsb.expedition33tracker.entities.Regiao;
import com.joaoprsb.expedition33tracker.enums.Ato;
import com.joaoprsb.expedition33tracker.exceptions.RegiaoDuplicadaException;
import com.joaoprsb.expedition33tracker.exceptions.RegiaoEmUsoException;
import com.joaoprsb.expedition33tracker.exceptions.RegiaoNaoEncontradaException;
import com.joaoprsb.expedition33tracker.repositories.MimicoRepository;
import com.joaoprsb.expedition33tracker.repositories.RegiaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RegiaoService {

    private final RegiaoRepository regiaoRepository;
    private final MimicoRepository mimicoRepository;

    public List<RegiaoResponseDto> listar(Ato ato, Boolean opcional) {
        List<Regiao> regioes;
        if (ato != null && opcional != null) {
            regioes = regiaoRepository.findByAtoAndOpcional(ato, opcional);
        } else if (ato != null) {
            regioes = regiaoRepository.findByAto(ato);
        } else if (opcional != null) {
            regioes = regiaoRepository.findByOpcional(opcional);
        } else {
            regioes = regiaoRepository.findAll();
        }

        return regioes.stream()
                .map(RegiaoResponseDto::de)
                .toList();
    }

    public RegiaoResponseDto buscarPorId(Long id) {
        return RegiaoResponseDto.de(buscarEntidadePorId(id));
    }

    @Transactional
    public RegiaoResponseDto cadastrar(RegiaoRequestDto requestDto) {
        String nome = requestDto.nome().strip();

        if (regiaoRepository.existsByNomeIgnoreCase(nome)) {
            throw new RegiaoDuplicadaException(nome);
        }

        Regiao regiao = new Regiao();
        regiao.setNome(nome);
        regiao.setAto(requestDto.ato());
        regiao.setOpcional(Boolean.TRUE.equals(requestDto.opcional()));
        regiao.setDescricao(limparTextoOpcional(requestDto.descricao()));

        return RegiaoResponseDto.de(regiaoRepository.save(regiao));
    }

    @Transactional
    public RegiaoResponseDto atualizar(Long id, RegiaoRequestDto requestDto) {
        Regiao regiao = buscarEntidadePorId(id);
        String nome = requestDto.nome().strip();

        if (regiaoRepository.existsByNomeIgnoreCaseAndIdNot(nome, id)) {
            throw new RegiaoDuplicadaException(nome);
        }

        regiao.setNome(nome);
        regiao.setAto(requestDto.ato());
        if (requestDto.opcional() != null) {
            regiao.setOpcional(requestDto.opcional());
        }
        regiao.setDescricao(limparTextoOpcional(requestDto.descricao()));

        return RegiaoResponseDto.de(regiaoRepository.save(regiao));
    }

    @Transactional
    public void deletar(Long id) {
        Regiao regiao = buscarEntidadePorId(id);
        if (mimicoRepository.existsByRegiaoId(id)) {
            throw new RegiaoEmUsoException(id);
        }
        regiaoRepository.delete(regiao);
    }

    private Regiao buscarEntidadePorId(Long id) {
        return regiaoRepository.findById(id)
                .orElseThrow(() -> new RegiaoNaoEncontradaException(id));
    }

    private String limparTextoOpcional (String texto) {
        if (texto == null || texto.isBlank()) return null;
        return texto.strip();
    }
}
