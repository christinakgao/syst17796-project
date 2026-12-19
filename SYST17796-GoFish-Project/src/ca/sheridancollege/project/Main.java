/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.project;

import java.util.NoSuchElementException;

/**
 *
 * @author chris
 */
public class Main {

    // Main with error handling
    public static void main(String[] args) {
        try {
            new GoFishGame(new GameConsole()).play();
        } catch (NoSuchElementException e) {
            System.out.println("\nThe game ended early: input was closed.");
        } catch (RuntimeException e) {
            System.out.println("\nAn unexpected error occurred: " + e.getMessage());
        }
    }
    
}
