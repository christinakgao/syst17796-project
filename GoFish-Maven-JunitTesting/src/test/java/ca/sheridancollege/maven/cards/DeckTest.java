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
    
    // Good test
    @Test
    public void testDrawGood() {
        System.out.println("draw - good");
        Deck instance = new Deck();
        PlayingCard result = instance.draw();
        assertNotNull(result);
        assertEquals(51, instance.size());
    }

    // Bad test
    @Test
    public void testDrawBad() {
        System.out.println("draw - bad");
        Deck instance = new Deck();
        for (int i = 0; i < 52; i++) {
            instance.draw();
        }
        assertThrows(IllegalStateException.class, () -> instance.draw());
    }

    // Boundary test
    @Test
    public void testDrawBoundary() {
        System.out.println("draw - boundary");
        Deck instance = new Deck();
        for (int i = 0; i < 51; i++) {
            instance.draw();
        }
        assertEquals(1, instance.size());
        assertNotNull(instance.draw());
        assertTrue(instance.isEmpty());
    }
}
