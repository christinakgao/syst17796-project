/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ca.sheridancollege.maven.cards;

import ca.sheridancollege.maven.enums.Rank;
import ca.sheridancollege.maven.enums.Suit;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author chris
 */
public class HandTest {
    
    public HandTest() {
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
    
    // removeAllOfRank testing

    // Good test: both kings are removed, the five stays
    @Test
    public void testRemoveAllOfRankGood() {
        System.out.println("removeAllOfRank - good");
        Rank rank = Rank.KING;
        Hand instance = new Hand();
        instance.addCard(new PlayingCard(Suit.HEARTS, Rank.KING));
        instance.addCard(new PlayingCard(Suit.SPADES, Rank.KING));
        instance.addCard(new PlayingCard(Suit.CLUBS, Rank.FIVE));
        int expResult = 2;
        int result = instance.removeAllOfRank(rank).size();
        assertEquals(expResult, result);
    }

    // Bad test: rank not in the hand removes nothing
    @Test
    public void testRemoveAllOfRankBad() {
        System.out.println("removeAllOfRank - bad");
        Rank rank = Rank.ACE;
        Hand instance = new Hand();
        instance.addCard(new PlayingCard(Suit.HEARTS, Rank.KING));
        int expResult = 0;
        int result = instance.removeAllOfRank(rank).size();
        assertEquals(expResult, result);
    }

    // Boundary test: empty hand removes nothing
    @Test
    public void testRemoveAllOfRankBoundary() {
        System.out.println("removeAllOfRank - boundary");
        Rank rank = Rank.KING;
        Hand instance = new Hand();
        int expResult = 0;
        int result = instance.removeAllOfRank(rank).size();
        assertEquals(expResult, result);
    }
}
