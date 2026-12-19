/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ca.sheridancollege.maven.cards;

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
public class DeckTest {
    
    public DeckTest() {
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
    
    // Good test: drawing one card leaves 51 in the deck
    @Test
    public void testDrawGood() {
        System.out.println("draw - good");
        Deck instance = new Deck();
        int expResult = 51;
        instance.draw();
        int result = instance.size();
        assertEquals(expResult, result);
    }

    // Bad test: drawing from an empty deck is rejected and the deck stays empty
    @Test
    public void testDrawBad() {
        System.out.println("draw - bad");
        Deck instance = new Deck();
        for (int i = 0; i < 52; i++) {
            instance.draw();
        }
        assertThrows(IllegalStateException.class, () -> instance.draw());
        int expResult = 0;
        int result = instance.size();
        assertEquals(expResult, result);
    }

    // Boundary test: drawing the last card leaves the deck empty
    @Test
    public void testDrawBoundary() {
        System.out.println("draw - boundary");
        Deck instance = new Deck();
        for (int i = 0; i < 52; i++) {
            instance.draw();
        }
        boolean expResult = true;
        boolean result = instance.isEmpty();
        assertEquals(expResult, result);
    }
}
