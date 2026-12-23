package com.joaoprsb.expedition33tracker.services;

import com.joaoprsb.expedition33tracker.dtos.PersonagemResponseDto;
import com.joaoprsb.expedition33tracker.exceptions.PersonagemNaoEncontradoException;
import com.joaoprsb.expedition33tracker.repositories.PersonagemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PersonagemService {

    private final PersonagemRepository personagemRepository;

    public List<PersonagemResponseDto> listarTodos() {
        return personagemRepository.findAllByOrderByNomeAsc().stream()
                .map(PersonagemResponseDto::de)
                .toList();
    }

    public PersonagemResponseDto buscarPorId(Long id) {
        return personagemRepository.findById(id)
                .map(PersonagemResponseDto::de)
                .orElseThrow(() -> new PersonagemNaoEncontradoException(id));
    }

    public PersonagemResponseDto buscarPorSlug(String slug) {
        String slugNormalizado = slug.strip().toLowerCase(Locale.ROOT);
        return personagemRepository.findBySlugIgnoreCase(slugNormalizado)
                .map(PersonagemResponseDto::de)
                .orElseThrow(() -> new PersonagemNaoEncontradoException(slugNormalizado));
    }
}
