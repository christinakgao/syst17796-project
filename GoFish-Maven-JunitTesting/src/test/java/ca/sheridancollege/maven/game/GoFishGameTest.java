/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ca.sheridancollege.maven.game;

import ca.sheridancollege.maven.cards.PlayingCard;
import ca.sheridancollege.maven.enums.Rank;
import ca.sheridancollege.maven.enums.Suit;
import ca.sheridancollege.maven.player.GoFishPlayer;
import ca.sheridancollege.maven.player.Player;
import java.util.ArrayList;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;

/**
 *
 * @author chris
 */
public class GoFishGameTest {
    
    public GoFishGameTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    // Setup

    private GoFishPlayer a;
    private GoFishPlayer b;
    private GoFishGame instance;

    @BeforeEach
    public void setUp() {
        a = new GoFishPlayer("Christina");
        b = new GoFishPlayer("Frankie");
        instance = new GoFishGame(new GameConsole());
        ArrayList<Player> list = new ArrayList<>();
        list.add(a);
        list.add(b);
        instance.setPlayers(list);
    }

    @AfterEach
    public void tearDown() {
    }

    // Good test: the target holds two kings, so 2 cards are transferred
    @Test
    public void testAskForCardGood() {
        System.out.println("askForCard - good");
        b.getHand().addCard(new PlayingCard(Suit.HEARTS, Rank.KING));
        b.getHand().addCard(new PlayingCard(Suit.SPADES, Rank.KING));
        int expResult = 2;
        int result = instance.askForCard(a, b, Rank.KING);
        assertEquals(expResult, result);
    }

    // Bad test: asking yourself is rejected and your hand is unchanged
    @Test
    public void testAskForCardBad() {
        System.out.println("askForCard - bad");
        a.getHand().addCard(new PlayingCard(Suit.HEARTS, Rank.KING));
        assertThrows(IllegalArgumentException.class,
                () -> instance.askForCard(a, a, Rank.KING));
        int expResult = 1;
        int result = a.getHand().size();
        assertEquals(expResult, result);
    }

    // Boundary test: the target has no kings, so 0 cards are transferred
    @Test
    public void testAskForCardBoundary() {
        System.out.println("askForCard - boundary");
        a.getHand().addCard(new PlayingCard(Suit.HEARTS, Rank.TWO));
        b.getHand().addCard(new PlayingCard(Suit.HEARTS, Rank.FIVE));
        int expResult = 0;
        int result = instance.askForCard(a, b, Rank.KING);
        assertEquals(expResult, result);
    }

}
