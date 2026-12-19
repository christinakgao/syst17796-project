/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.maven.enums;

/**
 *
 * @author chris
 */
public enum Rank {
    ACE("A"), TWO("2"), THREE("3"), FOUR("4"), FIVE("5"), SIX("6"), SEVEN("7"),
    EIGHT("8"), NINE("9"), TEN("10"), JACK("J"), QUEEN("Q"), KING("K");

    private final String symbol;

    Rank(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    // Returns the rank matching user text such as "8" or "k"
    public static Rank fromSymbol(String text) {
        for (Rank rank : values()) {
            if (rank.symbol.equalsIgnoreCase(text.trim())) {
                return rank;
            }
        }
        return null;
    }
}