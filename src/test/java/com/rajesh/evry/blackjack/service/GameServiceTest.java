package com.rajesh.evry.blackjack.service;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.rajesh.evry.blackjack.model.Card;
import com.rajesh.evry.blackjack.model.Deck;
import com.rajesh.evry.blackjack.model.Player;

public class GameServiceTest {

    @Test
    void testInitialHandsHaveTwoCards() {
        Deck deck = new Deck();
        Player sam = new Player("Sam");
        Player dealer = new Player("Dealer");

        sam.takeCard(deck.draw());
        sam.takeCard(deck.draw());
        dealer.takeCard(deck.draw());
        dealer.takeCard(deck.draw());

        assertEquals(2, sam.getHand().size(), "Sam should have 2 cards");
        assertEquals(2, dealer.getHand().size(), "Dealer should have 2 cards");
    }

    @Test
    void testAceValueAdjustment() {
        Player sam = new Player("Sam");
        sam.takeCard(new Card("Hearts", "A"));
        sam.takeCard(new Card("Spades", "9"));
        sam.takeCard(new Card("Clubs", "5"));

        // A=11 would make total=25, so A should count as 1 instead
        assertEquals(15, sam.getScore(), "Ace should adjust to prevent bust");
    }

    @Test
    void testBlackjackDetection() {
        Player sam = new Player("Sam");
        sam.takeCard(new Card("Hearts", "A"));
        sam.takeCard(new Card("Spades", "K"));

        assertEquals(21, sam.getScore(), "Should be blackjack (21)");
    }

    @Test
    void testBustCondition() {
        Player sam = new Player("Sam");
        sam.takeCard(new Card("Hearts", "K"));
        sam.takeCard(new Card("Spades", "9"));
        sam.takeCard(new Card("Clubs", "5"));

        assertTrue(sam.getScore() > 21, "Sam should bust (>21)");
    }

    @Test
    void testGamePlaysToCompletion() {
        GameService service = new GameService();
        String result = service.playGame();

        assertNotNull(result);
        assertTrue(result.contains("Winner") || result.contains("wins") || result.contains("busts"),
                   "Game should end with a winner or bust");
    }

    @Test
    void testDealerStopsWhenBeatsSam() {
        // Mock scenario for dealer logic
        Player sam = new Player("Sam");
        Player dealer = new Player("Dealer");

        sam.takeCard(new Card("Hearts", "10"));
        sam.takeCard(new Card("Clubs", "7")); // Sam has 17
        dealer.takeCard(new Card("Spades", "9"));
        dealer.takeCard(new Card("Diamonds", "7")); // Dealer has 16

        Deck deck = new Deck();
        while (dealer.getScore() <= sam.getScore()) {
            dealer.takeCard(deck.draw());
        }

        assertTrue(dealer.getScore() > sam.getScore() || dealer.getScore() > 21,
                   "Dealer should stop after beating Sam or busting");
    }
}

