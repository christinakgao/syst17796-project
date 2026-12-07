/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.project;

import java.util.ArrayList;

/*
 *
 * @author Ke Xin (Christina) Gao
 */
public class GoFishPlayer extends Player {
    
    private static final int BOOK_SIZE = 4;
    
    private final Hand hand;
    private final ArrayList<CardBook> books;
    
    // Constructors
    public GoFishPlayer(String name) {
        super(validateName(name));
        this.hand = new Hand();
        this.books = new ArrayList<>();
    }
    
    public Hand getHand() {
        return this.hand;
    }
    
    public int getBookCount() {
        
    }
    
    public void addBook(CardBook book) {
        
    }

    @Override
    public void play() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
