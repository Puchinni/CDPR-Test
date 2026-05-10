package org.example.cdprojectred.service;

import lombok.RequiredArgsConstructor;
import org.example.cdprojectred.dto.GameDto;
import org.example.cdprojectred.entity.Game;
import org.example.cdprojectred.exception.GameNotFoundException;
import org.example.cdprojectred.mapper.GameMapper;
import org.example.cdprojectred.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository gameRepository;
    private final GameMapper gameMapper;

    public List<GameDto> getAllGames() {
        return gameRepository.findAll().stream()
                .map(gameMapper::toDto)
                .toList();
    }

    public GameDto createGame(GameDto gameDto) {
        Game game = gameMapper.toEntity(gameDto);
        Game savedGame = gameRepository.save(game);

        return gameMapper.toDto(savedGame);
    }

    public GameDto updateGame(Long id, GameDto gameDto) {
        Game existingGame = gameRepository.findById(id)
                .orElseThrow(() -> new GameNotFoundException("Game with id: " + id + " wasnt found"));

        existingGame.setTitle(gameDto.getTitle());
        existingGame.setDescription(gameDto.getDescription());
        existingGame.setPrice(gameDto.getPrice());
        existingGame.setGenre(gameDto.getGenre());

        Game updatedGame = gameRepository.save(existingGame);
        return gameMapper.toDto(updatedGame);
    }

    public void deleteGame(Long id) {
        if (!gameRepository.existsById(id)) {
            throw new GameNotFoundException("Game with id: " + id + " wasnt found");
        }

        gameRepository.deleteById(id);
    }

    public List<GameDto> searchGames(String title) {
        return gameRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(gameMapper::toDto)
                .toList();
    }
}
