/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author chris
 */
public class Hand extends GroupOfCards {
    private static final int BOOK_SIZE = 4;

    // Hand initiates with size because of GroupOfCards validation
    public Hand() {
        super(5);
    }

    public void addCard(PlayingCard card) {
        if (card == null) {
            throw new IllegalArgumentException("Card cannot be null");
        }
        getCards().add(card);
    }

    public int size() {
        return getCards().size();
    }

    public boolean isEmpty() {
        return getCards().isEmpty();
    }

    public int countRank(Rank rank) {
        int count = 0;
        for (Card card : getCards()) {
            if (((PlayingCard) card).getRank() == rank) {
                count++;
            }
        }
        return count;
    }

    public boolean hasRank(Rank rank) {
        return countRank(rank) > 0;
    }

    public List<PlayingCard> removeAllOfRank(Rank rank) {
        List<PlayingCard> removed = new ArrayList<>();
        for (Card card : getCards()) {
            PlayingCard playingCard = (PlayingCard) card;
            if (playingCard.getRank() == rank) {
                removed.add(playingCard);
            }
        }
        getCards().removeAll(removed);
        return removed;
    }

    public boolean makeBook(Rank rank) {
        if (countRank(rank) != BOOK_SIZE) {
            return false;
        }
        removeAllOfRank(rank);
        return true;
    }

    @Override
    public String toString() {
        List<PlayingCard> sorted = new ArrayList<>();
        for (Card card : getCards()) {
            sorted.add((PlayingCard) card);
        }
        sorted.sort((a, b) -> a.getRank().compareTo(b.getRank()));
        return sorted.toString();
    }
    
}
