/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.maven.game;

import ca.sheridancollege.maven.player.GoFishPlayer;
import ca.sheridancollege.maven.player.Player;
import java.util.ArrayList;

/**
 *
 * @author chris
 */
public class GameLobby {
    public static final int MIN_PLAYERS = 2;
    public static final int MAX_PLAYERS = 5;
    private final ArrayList<Player> players = new ArrayList<>();

     // Throws IllegalArgumentException if the name is blank or already taken and throws IllegalStateException if the lobby is full
    public void addPlayer(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        if (players.size() >= MAX_PLAYERS) {
            throw new IllegalStateException("The lobby is full (max " + MAX_PLAYERS + " players).");
        }
        for (Player player : players) {
            if (player.getName().equalsIgnoreCase(name.trim())) {
                throw new IllegalArgumentException("The name \"" + name.trim() + "\" is already taken.");
            }
        }
        players.add(new GoFishPlayer(name.trim()));
    }

    public ArrayList<Player> getPlayers() {
        return new ArrayList<>(players);
    }
}
