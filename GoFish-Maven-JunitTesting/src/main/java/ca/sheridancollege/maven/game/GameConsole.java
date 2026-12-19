/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.maven.game;

import ca.sheridancollege.maven.enums.Rank;
import ca.sheridancollege.maven.player.GoFishPlayer;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 *
 * @author chris
 */
public class GameConsole {
    private final Scanner scanner = new Scanner(System.in);

    public void show(String message) {
        System.out.println(message);
    }

    public String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public int readInt(String prompt, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("min cannot be greater than max");
        }
        while (true) {
            try {
                int value = Integer.parseInt(readText(prompt));
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
            }
            show("Please enter a number from " + min + " to " + max + ".");
        }
    }

    public Rank readRank(String prompt) {
        while (true) {
            Rank rank = Rank.fromSymbol(readText(prompt));
            if (rank != null) {
                return rank;
            }
            show("Please enter A, 2-10, J, Q or K.");
        }
    }

    public void passTo(GoFishPlayer player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null");
        }
        clear();
        readText("Pass to " + player.getName() + " and press Enter...");
    }

    // Prints empty lines so that previous player's turn is not shown on the console display
    public void clear() {
        System.out.println("\n".repeat(40));
    }

    public void showState(GoFishPlayer active, List<GoFishPlayer> players, int deckSize) {
        if (active == null || players == null) {
            throw new IllegalArgumentException("Active player and player list are required");
        }
        show("\n===== " + active.getName() + "'s turn =====");
        show("Cards in draw deck: " + deckSize);
        for (GoFishPlayer player : players) {
            show(player.getName() + ": " + player.getHand().size() + " cards, books " + player.getBooks());
        }
        show("Your hand: " + active.getHand());
    }
}
