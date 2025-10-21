package com.rajesh.evry.blackjack.model;


import java.util.*;

public class Player {
    private final String name;
    private final List<Card> hand = new ArrayList<>();

    public Player(String name) {
        this.name = name;
    }

    public void takeCard(Card card) {
        hand.add(card);
    }

    public int getScore() {
        int score = 0;
        int aceCount = 0;

        for (Card c : hand) {
            score += c.getValue();
            if (c.getRank().equals("A")) aceCount++;
        }

        // Adjust for Aces if score > 21
        while (score > 21 && aceCount > 0) {
            score -= 10;
            aceCount--;
        }
        return score;
    }

    public String getName() { return name; }
    public List<Card> getHand() { return hand; }

    @Override
    public String toString() {
        return name + " " + hand + " (score=" + getScore() + ")";
    }
}
