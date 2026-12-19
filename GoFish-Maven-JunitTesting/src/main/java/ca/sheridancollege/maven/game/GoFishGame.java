/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.maven.game;

import ca.sheridancollege.maven.cards.Deck;
import ca.sheridancollege.maven.cards.PlayingCard;
import ca.sheridancollege.maven.dice.Die;
import ca.sheridancollege.maven.enums.Rank;
import ca.sheridancollege.maven.player.GoFishPlayer;
import ca.sheridancollege.maven.player.Player;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author chris
 */
public class GoFishGame extends Game{
    private static final int STARTING_HAND_SIZE = 5;
    private final GameConsole console;
    private final Deck deck = new Deck();
    private final Die die = new Die();
    private int currentIndex = 0;

    public GoFishGame(GameConsole console) {
        super("Go Fish");
        if (console == null) {
            throw new IllegalArgumentException("Console cannot be null");
        }
        this.console = console;
    }

    @Override
    public void play() {
        registerPlayers();
        deck.shuffle();
        deal();
        currentIndex = chooseFirstPlayer();
        while (!isGameOver()) {
            takeTurn(getCurrentPlayer());
            if (!isGameOver()) {
                nextTurn();
            }
        }
        declareWinner();
    }

    private void registerPlayers() {
        GameLobby lobby = new GameLobby();
        int count = console.readInt("How many players (2-5)? ",
                GameLobby.MIN_PLAYERS, GameLobby.MAX_PLAYERS);
        while (lobby.getPlayers().size() < count) {
            String name = console.readText("Name for player " + (lobby.getPlayers().size() + 1) + ": ");
            try {
                lobby.addPlayer(name);
            } catch (IllegalArgumentException e) {
                console.show(e.getMessage());
            }
        }
        setPlayers(lobby.getPlayers());
    }

    private List<GoFishPlayer> getGoFishPlayers() {
        List<GoFishPlayer> result = new ArrayList<>();
        for (Player player : getPlayers()) {
            result.add((GoFishPlayer) player);
        }
        return result;
    }

    public GoFishPlayer getCurrentPlayer() {
        return getGoFishPlayers().get(currentIndex);
    }

    public void deal() {
        for (int i = 0; i < STARTING_HAND_SIZE; i++) {
            for (GoFishPlayer player : getGoFishPlayers()) {
                player.getHand().addCard(deck.draw());
            }
        }
    }

    // Rolls for each player and rerolls ties for highest
    private int chooseFirstPlayer() {
        List<GoFishPlayer> contenders = getGoFishPlayers();
        while (contenders.size() > 1) {
            List<GoFishPlayer> highest = new ArrayList<>();
            int best = 0;
            for (GoFishPlayer player : contenders) {
                int roll = die.roll().getValue();
                console.show(player.getName() + " rolled a " + roll);
                if (roll > best) {
                    best = roll;
                    highest.clear();
                }
                if (roll == best) {
                    highest.add(player);
                }
            }
            if (highest.size() > 1) {
                console.show("Tie for highest. Rerolling...");
            }
            contenders = highest;
        }
        console.show(contenders.get(0).getName() + " goes first!");
        console.readText("Press Enter to start...");
        return getPlayers().indexOf(contenders.get(0));
    }

    // Player turn choices
    private void takeTurn(GoFishPlayer active) {
        console.passTo(active);
        boolean asked = false;
        while (!isGameOver()) {
            console.showState(active, getGoFishPlayers(), deck.size());
            console.show("1. Ask for a card" + (asked ? " (already done)" : ""));
            console.show("2. Make a book");
            console.show("3. End turn");
            int choice = console.readInt("Choice: ", 1, 3);
            try {
                if (choice == 1) {
                    if (asked) {
                        throw new IllegalStateException("You can only ask once per turn.");
                    }
                    GoFishPlayer target = chooseTarget(active);
                    Rank rank = console.readRank("Which value (A, 2-10, J, Q, K)? ");
                    int received = askForCard(active, target, rank);
                    if (received > 0) {
                        console.show(target.getName() + " gave you " + received + " card(s).");
                    } else {
                        console.show(target.getName() + " says: Go fish! You have received a card from the deck instead.");
                    }
                    asked = true; // only set once the ask succeeded
                } else if (choice == 2) {
                    Rank rank = console.readRank("Make a book of which value? ");
                    active.makeBook(rank);
                    console.show("Book created!");
                } else if (asked) {
                    return;
                } else {
                    throw new IllegalStateException("You must ask for a card before ending your turn.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                console.show("Invalid move: " + e.getMessage());
            }
        }
    }

    private GoFishPlayer chooseTarget(GoFishPlayer active) {
        List<GoFishPlayer> targets = getGoFishPlayers();
        targets.remove(active);
        for (int i = 0; i < targets.size(); i++) {
            console.show((i + 1) + ". " + targets.get(i).getName());
        }
        return targets.get(console.readInt("Who do you want to ask? ", 1, targets.size()) - 1);
    }

    // Throws IllegalArgumentException if a player or rank is null, or a player asks themselves
    public int askForCard(GoFishPlayer active, GoFishPlayer target, Rank rank) {
        if (active == null || target == null || rank == null) {
            throw new IllegalArgumentException("A player and a card value must be chosen.");
        }
        if (active == target) {
            throw new IllegalArgumentException("You cannot ask yourself for a card.");
        }
        List<PlayingCard> received = target.getHand().removeAllOfRank(rank);
        for (PlayingCard card : received) {
            active.getHand().addCard(card);
        }
        if (received.isEmpty() && !deck.isEmpty()) {
            active.getHand().addCard(deck.draw());
        }
        return received.size();
    }

    // Moves to the next player clockwise
    public void nextTurn() {
        currentIndex = (currentIndex + 1) % getPlayers().size();
    }

    public boolean isGameOver() {
        for (GoFishPlayer player : getGoFishPlayers()) {
            if (player.getHand().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public List<GoFishPlayer> getWinners() {
        List<GoFishPlayer> winners = new ArrayList<>();
        int most = -1;
        for (GoFishPlayer player : getGoFishPlayers()) {
            int count = player.getBooks().size();
            if (count > most) {
                most = count;
                winners.clear();
            }
            if (count == most) {
                winners.add(player);
            }
        }
        return winners;
    }

    @Override
    public void declareWinner() {
        console.show("\n===== Game over =====");
        for (GoFishPlayer player : getGoFishPlayers()) {
            console.show(player.getName() + ": " + player.getBooks().size() + " book(s) " + player.getBooks());
        }
        List<GoFishPlayer> winners = getWinners();
        if (winners.size() == 1) {
            console.show(winners.get(0).getName() + " wins!");
        } else {
            List<String> names = new ArrayList<>();
            for (GoFishPlayer player : winners) {
                names.add(player.getName());
            }
            console.show("It's a tie between " + String.join(" and ", names) + "!");
        }
    }
}
