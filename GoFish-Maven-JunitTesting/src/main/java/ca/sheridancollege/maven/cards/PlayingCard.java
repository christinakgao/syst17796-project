/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.maven.cards;

import ca.sheridancollege.maven.enums.Rank;
import ca.sheridancollege.maven.enums.Suit;

/**
 *
 * @author chris
 */
public class PlayingCard extends Card {
    private final Suit suit;
    private final Rank rank;

    public PlayingCard(Suit suit, Rank rank) {
        if (suit == null || rank == null) {
            throw new IllegalArgumentException("Suit and rank cannot be null");
        }
        this.suit = suit;
        this.rank = rank;
    }

    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    @Override
    public String toString() {
        return rank.getSymbol() + " of " + suit;
    }
}
