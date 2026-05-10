package org.example.cdprojectred;

import lombok.RequiredArgsConstructor;
import org.example.cdprojectred.entity.Game;
import org.example.cdprojectred.repository.GameRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final GameRepository gameRepository;

    @Override
    public void run(String... args) {
        if (gameRepository.count() == 0) {
            gameRepository.saveAll(List.of(
                    Game.builder()
                            .title("The Witcher 3: Wild Hunt")
                            .description("The Witcher 3: Wild Hunt is a 2015 action role-playing game developed and published by CD Projekt. It is the sequel to the 2011 game The Witcher 2: Assassins of Kings and the third game in The Witcher video game series, played in an open world with a third-person perspective. The games follow the Witcher series of fantasy novels by Polish author Andrzej Sapkowski.")
                            .price(new BigDecimal("99.99"))
                            .genre("RPG")
                            .build(),
                    Game.builder()
                            .title("Cyberpunk 2077")
                            .description("Cyberpunk 2077 is a 2020 action role-playing game developed by CD Projekt Red and published by CD Projekt. Based on Mike Pondsmith's Cyberpunk tabletop game series, the plot is set in the fictional metropolis of Night City in California, within the dystopian Cyberpunk universe. The player assumes the role of V (voiced by Gavin Drea or Cherami Leigh depending on the player character's gender), a mercenary who gets reluctantly imbued with a cybernetic biochip containing an engram of legendary rockstar and terrorist Johnny Silverhand (voiced by Keanu Reeves). As Johnny's consciousness begins overwriting V's own, the two must work together to separate from each other and save V's life.")
                            .price(new BigDecimal("199.00"))
                            .genre("Action RPG")
                            .build()
            ));
            System.out.println("Database initialized with default games");
        }
    }
}
