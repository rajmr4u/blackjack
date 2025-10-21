package com.rajesh.evry.blackjack.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rajesh.evry.blackjack.service.GameService;

@RestController
@RequestMapping("/api/game")
public class GameController {

	@Autowired
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/play")
    public String play() {
        return gameService.playGame();
    }
}
