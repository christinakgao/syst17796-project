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
public class Deck extends GroupOfCards {
    
    public Deck() {
        super(52);
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                getCards().add(new PlayingCard(suit, rank));
            }
        }
    }

    public boolean isEmpty() {
        return getCards().isEmpty();
    }

    public int size() {
        return getCards().size();
    }

    public PlayingCard draw() {
        if (isEmpty()) {
            throw new IllegalStateException("Cannot draw from an empty deck");
        }
        return (PlayingCard) getCards().remove(size() - 1);
    }
    
}
