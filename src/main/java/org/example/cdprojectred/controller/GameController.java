package org.example.cdprojectred.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.cdprojectred.dto.GameDto;
import org.example.cdprojectred.service.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameDto addGame(@Valid @RequestBody GameDto gameDto) {
        return gameService.createGame(gameDto);
    }

    @PutMapping("/{id}")
    public GameDto updateGame(@PathVariable Long id, @Valid @RequestBody GameDto gameDto) {
        return gameService.updateGame(id, gameDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGame(@PathVariable Long id) {
        gameService.deleteGame(id);
    }

    @GetMapping
    public List<GameDto> getAllGames(@RequestParam(required = false) String title) {
        if (title != null && !title.isBlank()) {
            return gameService.searchGames(title);
        }

        return gameService.getAllGames();
    }
}
