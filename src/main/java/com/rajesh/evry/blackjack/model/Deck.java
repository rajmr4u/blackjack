package com.rajesh.evry.blackjack.model;



import java.util.*;

public class Deck {
    private final List<Card> cards;

    public Deck() {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2","3","4","5","6","7","8","9","10","J","Q","K","A"};

        cards = new ArrayList<>();
        for (String suit : suits) {
            for (String rank : ranks) {
                cards.add(new Card(suit, rank));
            }
         //   System.out.println("Cards in Deck {} "+cards);       
          }
        shuffle();
    }

    public void shuffle() {
        Collections.shuffle(cards);
    }

    public Card draw() {
    	System.out.println("Cards in Deck {} "+cards);  
        return cards.remove(0);
    }
}
