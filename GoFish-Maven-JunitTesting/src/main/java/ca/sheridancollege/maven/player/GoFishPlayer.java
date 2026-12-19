/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.maven.player;

import ca.sheridancollege.maven.cards.CardBook;
import ca.sheridancollege.maven.cards.Hand;
import ca.sheridancollege.maven.enums.Rank;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 *
 * @author Ke Xin (Christina) Gao
 */
public class GoFishPlayer extends Player {
    
    private final Hand hand = new Hand();
    private final List<CardBook> books = new ArrayList<>();

    public GoFishPlayer(String name) {
        super(name);
    }

    public Hand getHand() {
        return hand;
    }

    public List<CardBook> getBooks() {
        return Collections.unmodifiableList(books);
    }

    // Throws IllegalArgumentException if the rank is null and throws IllegalStateException if the condition is not met to make a Book
    public void makeBook(Rank rank) {
        if (rank == null) {
            throw new IllegalArgumentException("A rank must be chosen to make a book.");
        }
        if (!hand.removeBook(rank)) {
            throw new IllegalStateException("You need all four cards of that value to make a book.");
        }
        books.add(new CardBook(rank));
    }

    @Override
    public void play() {
    }
}
