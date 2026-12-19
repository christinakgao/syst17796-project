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
    
    // Good test
    @Test
    public void testAskForCardGood() {
        System.out.println("askForCard - good");
        b.getHand().addCard(new PlayingCard(Suit.HEARTS, Rank.KING));
        b.getHand().addCard(new PlayingCard(Suit.SPADES, Rank.KING));
        int result = instance.askForCard(a, b, Rank.KING);
        assertEquals(2, result);
        assertEquals(2, a.getHand().countRank(Rank.KING));
        assertEquals(0, b.getHand().size());
    }

    // Bad test
    @Test
    public void testAskForCard_Bad() {
        System.out.println("askForCard - bad");
        a.getHand().addCard(new PlayingCard(Suit.HEARTS, Rank.KING));
        assertThrows(IllegalArgumentException.class,
                () -> instance.askForCard(a, a, Rank.KING));
        assertEquals(1, a.getHand().size());
    }

    // Boundary test
    @Test
    public void testAskForCardBoundary() {
        System.out.println("askForCard - boundary");
        a.getHand().addCard(new PlayingCard(Suit.HEARTS, Rank.TWO));
        b.getHand().addCard(new PlayingCard(Suit.HEARTS, Rank.FIVE));
        int result = instance.askForCard(a, b, Rank.KING);
        assertEquals(0, result);
        assertEquals(2, a.getHand().size());
        assertEquals(1, b.getHand().size());
    }
}
