package com.rajesh.evry.blackjack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.rajesh.evry.blackjack.service.GameService;

@SpringBootApplication
public class BlackjackApplication {

	public static void main(String[] args) {
	    SpringApplication.run(BlackjackApplication.class, args);
		GameService game = new GameService();
        System.out.println(game.playGame());
	}

}
