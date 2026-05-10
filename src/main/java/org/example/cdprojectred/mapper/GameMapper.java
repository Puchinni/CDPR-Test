package org.example.cdprojectred.mapper;

import org.example.cdprojectred.dto.GameDto;
import org.example.cdprojectred.entity.Game;
import org.springframework.stereotype.Component;

@Component
public class GameMapper {
    public GameDto toDto(Game game) {
        return GameDto.builder()
                .id(game.getId())
                .title(game.getTitle())
                .description(game.getDescription())
                .price(game.getPrice())
                .genre(game.getGenre())
                .build();
    }

    public Game toEntity(GameDto dto) {
        return Game.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .genre(dto.getGenre())
                .build();
    }
}
