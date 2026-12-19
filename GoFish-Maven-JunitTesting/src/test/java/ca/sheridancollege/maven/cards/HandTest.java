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

    // Good test
    @Test
    public void testRemoveAllOfRankGood() {
        System.out.println("removeAllOfRank - good");
        Rank rank = Rank.KING;
        Hand instance = new Hand();
        instance.addCard(new PlayingCard(Suit.HEARTS, Rank.KING));
        instance.addCard(new PlayingCard(Suit.SPADES, Rank.KING));
        instance.addCard(new PlayingCard(Suit.CLUBS, Rank.FIVE));
        List<PlayingCard> result = instance.removeAllOfRank(rank);
        assertEquals(2, result.size());
        assertEquals(1, instance.size());
        assertFalse(instance.hasRank(Rank.KING));
    }

    // Bad test
    @Test
    public void testRemoveAllOfRankBad() {
        System.out.println("removeAllOfRank - bad");
        Rank rank = Rank.ACE;
        Hand instance = new Hand();
        instance.addCard(new PlayingCard(Suit.HEARTS, Rank.KING));
        List<PlayingCard> result = instance.removeAllOfRank(rank);
        assertTrue(result.isEmpty());
        assertEquals(1, instance.size());
    }

    // Boundary test
    @Test
    public void testRemoveAllOfRankBoundary() {
        System.out.println("removeAllOfRank - boundary");
        Rank rank = Rank.KING;
        Hand instance = new Hand();
        List<PlayingCard> result = instance.removeAllOfRank(rank);
        assertTrue(result.isEmpty());
        assertEquals(0, instance.size());
    }
}
