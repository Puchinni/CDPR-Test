package org.example.cdprojectred.service;

import org.example.cdprojectred.dto.GameDto;
import org.example.cdprojectred.entity.Game;
import org.example.cdprojectred.exception.GameNotFoundException;
import org.example.cdprojectred.mapper.GameMapper;
import org.example.cdprojectred.repository.GameRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GameServiceTest {

    @Mock
    private GameRepository gameRepository;

    @Mock
    private GameMapper gameMapper;

    @InjectMocks
    private GameService gameService;

    @Test
    void createGame_ShouldSaveAndReturnGame() {
        GameDto inputDto = GameDto.builder().title("The Witcher").price(BigDecimal.valueOf(19.99)).build();
        Game entity = Game.builder().title("The Witcher").price(BigDecimal.valueOf(19.99)).build();
        Game savedEntity = Game.builder().id(1L).title("The Witcher").price(BigDecimal.valueOf(19.99)).build();
        GameDto outputDto = GameDto.builder().id(1L).title("The Witcher").price(BigDecimal.valueOf(19.99)).build();

        when(gameMapper.toEntity(inputDto)).thenReturn(entity);
        when(gameRepository.save(entity)).thenReturn(savedEntity);
        when(gameMapper.toDto(savedEntity)).thenReturn(outputDto);

        GameDto result = gameService.createGame(inputDto);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("The Witcher", result.getTitle());

        verify(gameRepository).save(entity);
        verify(gameMapper).toEntity(inputDto);
        verify(gameMapper).toDto(savedEntity);
    }

    @Test
    void deleteGame_WhenGameExists_ShouldDelete() {
        Long gameId = 1L;
        when(gameRepository.existsById(gameId)).thenReturn(true);

        gameService.deleteGame(gameId);

        verify(gameRepository).deleteById(gameId);
    }

    @Test
    void deleteGame_WhenGameDoesNotExist_ShouldThrowException() {
        Long gameId = 99L;
        when(gameRepository.existsById(gameId)).thenReturn(false);

        GameNotFoundException exception = assertThrows(GameNotFoundException.class, () -> {
            gameService.deleteGame(gameId);
        });

        assertEquals("Game with id: " + gameId + " wasnt found", exception.getMessage());
        verify(gameRepository, never()).deleteById(anyLong());
    }

    @Test
    void getAllGames_ShouldReturnListOfGames() {
        Game game1 = Game.builder().id(1L).title("The Witcher 3").build();
        Game game2 = Game.builder().id(2L).title("Gwent: The Witcher Card Game").build();
        GameDto dto1 = GameDto.builder().id(1L).title("The Witcher 3").build();
        GameDto dto2 = GameDto.builder().id(2L).title("Gwent: The Witcher Card Game").build();

        when(gameRepository.findAll()).thenReturn(List.of(game1, game2));
        when(gameMapper.toDto(game1)).thenReturn(dto1);
        when(gameMapper.toDto(game2)).thenReturn(dto2);

        List<GameDto> result = gameService.getAllGames();

        assertEquals(2, result.size());
        verify(gameRepository).findAll();
        verify(gameMapper).toDto(game1);
        verify(gameMapper).toDto(game2);
    }

    @Test
    void searchGames_ShouldReturnMatchingGames() {
        String searchQuery = "cyber";
        Game game = Game.builder().id(1L).title("Cyberpunk 2077").build();
        GameDto dto = GameDto.builder().id(1L).title("Cyberpunk 2077").build();

        when(gameRepository.findByTitleContainingIgnoreCase(searchQuery)).thenReturn(List.of(game));
        when(gameMapper.toDto(game)).thenReturn(dto);

        List<GameDto> result = gameService.searchGames(searchQuery);

        assertEquals(1, result.size());
        assertEquals("Cyberpunk 2077", result.getFirst().getTitle());
        verify(gameRepository).findByTitleContainingIgnoreCase(searchQuery);
        verify(gameMapper).toDto(game);
    }

    @Test
    void updateGame_WhenGameExists_ShouldUpdateAndReturnGame() {
        Long gameId = 1L;
        GameDto updateRequest = GameDto.builder()
                .title("New Title")
                .price(BigDecimal.valueOf(49.99))
                .build();

        Game existingGame = Game.builder().id(gameId).title("Old Title").build();
        Game savedGame = Game.builder().id(gameId).title("New Title").build();
        GameDto updatedDto = GameDto.builder().id(gameId).title("New Title").build();

        when(gameRepository.findById(gameId)).thenReturn(Optional.of(existingGame));
        when(gameRepository.save(existingGame)).thenReturn(savedGame);
        when(gameMapper.toDto(savedGame)).thenReturn(updatedDto);

        GameDto result = gameService.updateGame(gameId, updateRequest);

        assertNotNull(result);
        assertEquals("New Title", result.getTitle());
        assertEquals("New Title", existingGame.getTitle());
        assertEquals(BigDecimal.valueOf(49.99), existingGame.getPrice());

        verify(gameRepository).save(existingGame);
        verify(gameRepository).findById(gameId);
        verify(gameMapper).toDto(savedGame);
    }

    @Test
    void updateGame_WhenGameDoesNotExist_ShouldThrowException() {
        Long gameId = 99L;
        GameDto updateRequest = GameDto.builder().title("The Witcher 4").build();

        when(gameRepository.findById(gameId)).thenReturn(Optional.empty());

        GameNotFoundException exception = assertThrows(GameNotFoundException.class, () -> {
            gameService.updateGame(gameId, updateRequest);
        });

        assertEquals("Game with id: " + gameId + " wasnt found", exception.getMessage());
        verify(gameRepository, never()).save(any());
    }
}