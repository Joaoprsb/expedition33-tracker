package com.joaoprsb.expedition33tracker.services;

import com.joaoprsb.expedition33tracker.dtos.MimicoRequestDto;
import com.joaoprsb.expedition33tracker.dtos.MimicoResponseDto;
import com.joaoprsb.expedition33tracker.entities.Mimico;
import com.joaoprsb.expedition33tracker.exceptions.MimicoDuplicadoException;
import com.joaoprsb.expedition33tracker.exceptions.MimicoNaoEncontradoException;
import com.joaoprsb.expedition33tracker.repositories.MimicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MimicoService {
    private final MimicoRepository mimicoRepository;

    public List<MimicoResponseDto> listar (String regiao, Boolean coletado) {
        boolean temRegiao = regiao != null && !regiao.isBlank();
        boolean temColetado = coletado != null;

        List<Mimico> mimicos;
        if (temRegiao && temColetado) {
            mimicos = mimicoRepository.findByRegiaoIgnoreCaseAndColetado(regiao.strip(), coletado);
        } else if (temRegiao) {
            mimicos = mimicoRepository.findByRegiaoIgnoreCase(regiao.strip());
        } else if (temColetado) {
            mimicos = mimicoRepository.findByColetado(coletado);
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
        String regiao = request.regiao().strip();

        if (mimicoRepository.existsByNomeIgnoreCaseAndRegiaoIgnoreCase(nome, regiao)) {
            throw new MimicoDuplicadoException(nome, regiao);
        }

        Mimico mimico = new Mimico();
        mimico.setNome(nome);
        mimico.setRegiao(regiao);
        mimico.setColetado(Boolean.TRUE.equals(request.coletado()));
        mimico.setAnotacoes(limparTextoOpcional(request.anotacoes()));

        return MimicoResponseDto.de(mimicoRepository.save(mimico));
    }

    @Transactional
    public MimicoResponseDto atualizar(Long id, MimicoRequestDto request) {
        Mimico mimico = buscarEntidadePorId(id);
        String nome = request.nome().strip();
        String regiao = request.regiao().strip();

        if (mimicoRepository.existsByNomeIgnoreCaseAndRegiaoIgnoreCaseAndIdNot(nome, regiao, id)) {
            throw new MimicoDuplicadoException(nome, regiao);
        }

        mimico.setNome(nome);
        mimico.setRegiao(regiao);
        if (request.coletado() != null) {
            mimico.setColetado(request.coletado());
        }
        mimico.setAnotacoes(limparTextoOpcional(request.anotacoes()));

        return MimicoResponseDto.de(mimicoRepository.save(mimico));
    }

    @Transactional
    public MimicoResponseDto alternarColetado(Long id) {
        Mimico mimico = buscarEntidadePorId(id);
        mimico.setColetado(!mimico.isColetado());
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

    private String limparTextoOpcional(String texto) {
        if (texto == null || texto.isBlank()) {
            return null;
        }
        return texto.strip();
    }
}
