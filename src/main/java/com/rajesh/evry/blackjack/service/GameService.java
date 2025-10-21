package com.rajesh.evry.blackjack.service;


import org.springframework.stereotype.Service;

import com.rajesh.evry.blackjack.model.Deck;
import com.rajesh.evry.blackjack.model.Player;

@Service
public class GameService {

    public String playGame() {
        Deck deck = new Deck();
        Player sam = new Player("Sam");
        Player dealer = new Player("Dealer");

        // Deal two cards each
        sam.takeCard(deck.draw());
        dealer.takeCard(deck.draw());
        sam.takeCard(deck.draw());
        dealer.takeCard(deck.draw());

        StringBuilder log = new StringBuilder();
        log.append("Initial Hands:\n")
           .append(sam).append("\n")
           .append(dealer).append("\n\n");

        // Check for blackjack
        if (sam.getScore() == 21 && dealer.getScore() == 21)
            return log + "It's a draw! Both have Blackjack!";
        if (sam.getScore() == 21)
            return log + "Sam wins with Blackjack!";
        if (dealer.getScore() == 21)
            return log + "Dealer wins with Blackjack!";

        // Sam draws until >=17
        while (sam.getScore() < 17) {
            sam.takeCard(deck.draw());
            log.append("Sam draws -> ").append(sam).append("\n");
        }
        if (sam.getScore() > 21)
            return log + "Sam busts! Dealer wins.";

        // Dealer draws until > Sam
        while (dealer.getScore() <= sam.getScore()) {
            dealer.takeCard(deck.draw());
            log.append("Dealer draws -> ").append(dealer).append("\n");
            if (dealer.getScore() > 21)
                return log + "Dealer busts! Sam wins.";
        }

        // Determine winner
        String winner = dealer.getScore() > sam.getScore() ? "Dealer" : "Sam";
        log.append("\nFinal Results:\n")
           .append(sam).append("\n")
           .append(dealer).append("\n")
           .append("\nWinner: ").append(winner);

        return log.toString();
    }
}
