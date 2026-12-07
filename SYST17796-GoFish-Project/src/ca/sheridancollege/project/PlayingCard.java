/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.project;

/**
 *
 * @author chris
 */
public class PlayingCard extends Card {
    
    public enum Suit {
        HEARTS, CLUBS, SAPDES, DIAMONDS
    }
    
    public enum Value {
        ACE, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, TEN, JACK, QUEEN, KING
    }

    private Value value;
    private Suit suit;
    
    public PlayingCard(Value value, Suit suit) {
        this.value = value;
        this.suit = suit;
    }
    
    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }

    public Suit getSuit() {
        return suit;
    }

    public void setSuit(Suit suit) {
        this.suit = suit;
    }


    @Override
    public String toString() {
        return String.format""
    }
    
}
