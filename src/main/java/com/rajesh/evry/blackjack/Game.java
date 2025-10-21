package com.rajesh.evry.blackjack;

import com.rajesh.evry.blackjack.service.GameService;

public class Game {

	public static void main(String[] args) {
		GameService game = new GameService();
		System.out.print(game.playGame());

	}

}
