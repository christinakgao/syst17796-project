/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.project;

/**
 * A class that models each Player in the game. Players have an identifier, which should be unique.
 *
 * @author dancye
 * @author Paul Bonenfant Jan 2020
 */
public abstract class Player {

    private String name;

    // Validates before creating Player
    public Player(String name) {
        this.name = requireValidName(name); // Modified from base code
    }

    public String getName() {
        return name;
    }

    // Validates before setting name
    public void setName(String name) {
        this.name = requireValidName(name);
    }
    
    // Validating player input for player name
    private static String requireValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be null or blank");
        }
        return name.trim();
    }

    public abstract void play();

}
