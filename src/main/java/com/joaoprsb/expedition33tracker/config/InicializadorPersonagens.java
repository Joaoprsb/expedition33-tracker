package com.joaoprsb.expedition33tracker.config;

import com.joaoprsb.expedition33tracker.entities.Personagem;
import com.joaoprsb.expedition33tracker.repositories.PersonagemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class InicializadorPersonagens implements ApplicationRunner {

    private final PersonagemRepository repositorio;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        Set<String> slugsExistentes = repositorio.findAll().stream()
                .map(p -> p.getSlug().toLowerCase(Locale.ROOT))
                .collect(Collectors.toSet());

        List<Personagem> padroes = List.of(
                criar("Gustave", "gustave", "Overcharge", "Acumula cargas para liberar ataques elétricos mais fortes."),
                criar("Lune", "lune", "Stains", "Gera pigmentos elementais para potencializar suas magias."),
                criar("Maelle", "maelle", "Stances", "Alterna entre posturas de combate com bônus distintos."),
                criar("Sciel", "sciel", "Foretell", "Aplica cargas de previsão nos inimigos para amplificar dano."),
                criar("Verso", "verso", "Perfection", "Sobe de ranque conforme acerta golpes e evita dano."),
                criar("Monoco", "monoco", "Bestial Wheel", "Gira a roda de máscaras para reforçar habilidades transformadas.")
        );

        List<Personagem> novos = padroes.stream()
                .filter(p -> !slugsExistentes.contains(p.getSlug().toLowerCase(Locale.ROOT)))
                .toList();

        if (!novos.isEmpty()) {
            repositorio.saveAll(novos);
            log.info("Seed de personagens concluído: {} registro(s) adicionado(s).", novos.size());
        }
    }

    private Personagem criar(String nome, String slug, String mecanicaPrincipal, String descricao) {
        return new Personagem(null, nome, slug, mecanicaPrincipal, descricao, null);
    }
}
