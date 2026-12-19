/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ca.sheridancollege.maven.enums;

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
public class RankTest {
    
    public RankTest() {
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

    // Testing if ranks entered by user input is registered successfully

    // Good test: lowercase letter matches its rank
    @Test
    public void testFromSymbolGood() {
        System.out.println("fromSymbol - good");
        String text = "k";
        Rank expResult = Rank.KING;
        Rank result = Rank.fromSymbol(text);
        assertEquals(expResult, result);
    }

    // Bad test: a value that is not a rank gives no match
    @Test
    public void testFromSymbolBad() {
        System.out.println("fromSymbol - bad");
        String text = "11";
        Rank expResult = null;
        Rank result = Rank.fromSymbol(text);
        assertEquals(expResult, result);
    }

    // Boundary test: "10" is the only two-character symbol
    @Test
    public void testFromSymbolBoundary() {
        System.out.println("fromSymbol - boundary");
        String text = "10";
        Rank expResult = Rank.TEN;
        Rank result = Rank.fromSymbol(text);
        assertEquals(expResult, result);
    }
}
