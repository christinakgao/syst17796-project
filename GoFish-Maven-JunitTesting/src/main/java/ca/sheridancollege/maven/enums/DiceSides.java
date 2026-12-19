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
public enum DiceSides {
    ONE(1), TWO(2), THREE(3), FOUR(4), FIVE(5), SIX(6);

    private final int value;

    DiceSides(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}