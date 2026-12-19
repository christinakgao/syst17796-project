/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package ca.sheridancollege.maven.game;

import ca.sheridancollege.maven.player.Player;
import java.util.ArrayList;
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
public class GameLobbyTest {
    
    public GameLobbyTest() { 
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
    
    // Good test: a valid name is added
    @Test
    public void testAddPlayerGood() {
        System.out.println("addPlayer - good");
        String name = "Ann";
        GameLobby instance = new GameLobby();
        int expResult = 1;
        instance.addPlayer(name);
        int result = instance.getPlayers().size();
        assertEquals(expResult, result);
    }

    // Bad test: a blank name is rejected and nobody is added
    @Test
    public void testAddPlayerBad() {
        System.out.println("addPlayer - bad");
        String name = "";
        GameLobby instance = new GameLobby();
        assertThrows(IllegalArgumentException.class, () -> instance.addPlayer(name));
        int expResult = 0;
        int result = instance.getPlayers().size();
        assertEquals(expResult, result);
    }

    // Boundary test: the 5th player fits, the 6th is rejected
    @Test
    public void testAddPlayerBoundary() {
        System.out.println("addPlayer - boundary");
        GameLobby instance = new GameLobby();
        for (int i = 1; i <= GameLobby.MAX_PLAYERS; i++) {
            instance.addPlayer("Player" + i);
        }
        assertThrows(IllegalStateException.class, () -> instance.addPlayer("Extra"));
        int expResult = 5;
        int result = instance.getPlayers().size();
        assertEquals(expResult, result);
    }
}
