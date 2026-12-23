package com.joaoprsb.expedition33tracker.services;

import com.joaoprsb.expedition33tracker.dtos.MimicoRequestDto;
import com.joaoprsb.expedition33tracker.dtos.MimicoResponseDto;
import com.joaoprsb.expedition33tracker.entities.Mimico;
import com.joaoprsb.expedition33tracker.entities.Regiao;
import com.joaoprsb.expedition33tracker.enums.Ato;
import com.joaoprsb.expedition33tracker.exceptions.MimicoDuplicadoException;
import com.joaoprsb.expedition33tracker.exceptions.MimicoNaoEncontradoException;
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
public class MimicoService {
    private final MimicoRepository mimicoRepository;
    private final RegiaoRepository regiaoRepository;

    public List<MimicoResponseDto> listar(Long regiaoId, Ato ato) {
        List<Mimico> mimicos;
        if (regiaoId != null && ato != null) {
            mimicos = mimicoRepository.findByRegiaoIdAndRegiaoAto(regiaoId, ato);
        } else if (regiaoId != null) {
            mimicos = mimicoRepository.findByRegiaoId(regiaoId);
        } else if (ato != null) {
            mimicos = mimicoRepository.findByRegiaoAto(ato);
        } else {
            mimicos = mimicoRepository.findAll();
        }

        return mimicos.stream()
                .map(MimicoResponseDto::de)
                .toList();
    }

    public MimicoResponseDto buscarPorId(Long id) {
        return MimicoResponseDto.de(buscarEntidadePorId(id));
    }

    @Transactional
    public MimicoResponseDto cadastrar(MimicoRequestDto request) {
        String nome = request.nome().strip();
        Regiao regiao = buscarRegiaoPorId(request.regiaoId());

        if (mimicoRepository.existsByNomeIgnoreCaseAndRegiaoId(nome, regiao.getId())) {
            throw new MimicoDuplicadoException(nome, regiao.getNome());
        }

        Mimico mimico = new Mimico();
        mimico.setNome(nome);
        mimico.setRegiao(regiao);
        mimico.setPontoDeReferencia(limparTextoOpcional(request.pontoDeReferencia()));
        mimico.setComoChegar(limparTextoOpcional(request.comoChegar()));
        mimico.setRecompensa(limparTextoOpcional(request.recompensa()));

        return MimicoResponseDto.de(mimicoRepository.save(mimico));
    }

    @Transactional
    public MimicoResponseDto atualizar(Long id, MimicoRequestDto request) {
        Mimico mimico = buscarEntidadePorId(id);
        String nome = request.nome().strip();
        Regiao regiao = buscarRegiaoPorId(request.regiaoId());

        if (mimicoRepository.existsByNomeIgnoreCaseAndRegiaoAndIdNot(nome, regiao.getId(), id)) {
            throw new MimicoDuplicadoException(nome, regiao.getNome());
        }

        mimico.setNome(nome);
        mimico.setRegiao(regiao);
        mimico.setPontoDeReferencia(limparTextoOpcional(request.pontoDeReferencia()));
        mimico.setComoChegar(limparTextoOpcional(request.comoChegar()));
        mimico.setRecompensa(limparTextoOpcional(request.recompensa()));

        return MimicoResponseDto.de(mimicoRepository.save(mimico));
    }

    @Transactional
    public void deletar(Long id) {
        Mimico mimico = buscarEntidadePorId(id);
        mimicoRepository.delete(mimico);
    }

    private Mimico buscarEntidadePorId(Long id) {
        return mimicoRepository.findById(id)
                .orElseThrow(() -> new MimicoNaoEncontradoException(id));
    }

    private Regiao buscarRegiaoPorId(Long regiaoId) {
        return regiaoRepository.findById(regiaoId)
                .orElseThrow(() -> new RegiaoNaoEncontradaException(regiaoId));
    }

    private String limparTextoOpcional(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }
        return texto.strip();
    }
}
