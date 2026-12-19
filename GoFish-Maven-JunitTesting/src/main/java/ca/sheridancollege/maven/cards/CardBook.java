/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.maven.cards;

import ca.sheridancollege.maven.enums.Rank;

/**
 *
 * @author chris
 */
public class CardBook extends GroupOfCards {
    private static final int BOOK_SIZE = 4;
    private final Rank rank;

    public CardBook(Rank rank) {
        super(BOOK_SIZE);
        if (rank == null) {
            throw new IllegalArgumentException("Book rank cannot be null");
        }
        this.rank = rank;
    }

    public Rank getRank() {
        return rank;
    }

    @Override
    public String toString() {
        return rank.getSymbol();
    }
    
}
