/**
 * SYST 17796 Project
 * 
 * Name: Ke Xin (Christina) Gao
 * Student Number: 991610458
 * Date: Fall 2026
 */
package ca.sheridancollege.project;

import java.util.Random;

/**
 *
 * @author chris
 */
public class Die {
    private final Random random = new Random();

    public DiceSides roll() {
        DiceSides[] sides = DiceSides.values();
        return sides[random.nextInt(sides.length)];
    }
}
