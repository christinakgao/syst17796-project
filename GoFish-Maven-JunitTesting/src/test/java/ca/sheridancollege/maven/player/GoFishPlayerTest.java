/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ca.sheridancollege.maven.player;

import ca.sheridancollege.maven.cards.PlayingCard;
import ca.sheridancollege.maven.enums.Rank;
import ca.sheridancollege.maven.enums.Suit;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

/**
 *
 * @author chris
 */
public class GoFishPlayerTest {
    
    public GoFishPlayerTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }
    
    // Testing 2 methods from this class: setName and makeBook
    
    // setName tests
    
    // Good test
    @Test
    public void testSetNameGood() {
        System.out.println("setName - good");
        String name = "Christina";
        GoFishPlayer instance = new GoFishPlayer("Frankie");
        instance.setName(name);
        assertEquals("Christina", instance.getName());
    }

    // Bad test
    @Test
    public void testSetNameBad() {
        System.out.println("setName - bad");
        String name = "   ";
        GoFishPlayer instance = new GoFishPlayer("Frankie");
        assertThrows(IllegalArgumentException.class, () -> instance.setName(name));
        assertEquals("Frankie", instance.getName());
    }

    // Boundary test
    @Test
    public void testSetNameBoundary() {
        System.out.println("setName - boundary");
        String name = " B ";
        GoFishPlayer instance = new GoFishPlayer("Frankie");
        instance.setName(name);
        assertEquals("B", instance.getName());
    }
    
    // makeBook testing

    // Good test
    @Test
    public void testMakeBookGood() {
        System.out.println("makeBook - good");
        Rank rank = Rank.KING;
        GoFishPlayer instance = new GoFishPlayer("Christina");
        for (Suit suit : Suit.values()) {
            instance.getHand().addCard(new PlayingCard(suit, rank));
        }
        instance.makeBook(rank);
        assertEquals(1, instance.getBooks().size());
        assertEquals(Rank.KING, instance.getBooks().get(0).getRank());
        assertEquals(0, instance.getHand().size());
    }

    // Bad test
    @Test
    public void testMakeBookBad() {
        System.out.println("makeBook - bad");
        Rank rank = null;
        GoFishPlayer instance = new GoFishPlayer("Christina");
        for (Suit suit : Suit.values()) {
            instance.getHand().addCard(new PlayingCard(suit, Rank.KING));
        }
        assertThrows(IllegalArgumentException.class, () -> instance.makeBook(rank));
        assertEquals(0, instance.getBooks().size());
        assertEquals(4, instance.getHand().size());
    }

    // Boundary test
    @Test
    public void testMakeBookBoundary() {
        System.out.println("makeBook - boundary");
        Rank rank = Rank.KING;
        GoFishPlayer instance = new GoFishPlayer("Christina");
        instance.getHand().addCard(new PlayingCard(Suit.HEARTS, rank));
        instance.getHand().addCard(new PlayingCard(Suit.DIAMONDS, rank));
        instance.getHand().addCard(new PlayingCard(Suit.CLUBS, rank));
        assertThrows(IllegalStateException.class, () -> instance.makeBook(rank));
        assertEquals(0, instance.getBooks().size());
        assertEquals(3, instance.getHand().size());
    }
}
