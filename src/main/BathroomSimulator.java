/* *
 * Author: Tharin Deelaka Mahale
 * UoW ID: W1833548
 * IIT ID: 20200709
 * Module code: 6SENG006C
 * Unit: Coursework
 * Scenario: 3
 * */
package main;

import main.bathroom.Bathroom;
import main.bathroom.BathroomInstance;
import main.user.User;
import main.user.UserInstance;

import java.util.stream.IntStream;

public final class BathroomSimulator {// Main class
    private static final int STALL_COUNT = 6;
    private static final int USER_COUNT = 100;

    private BathroomSimulator() {}

    public static void main(String[] args) {
        final Bathroom bathroom = new BathroomInstance(STALL_COUNT);
        final User[] users = new User[USER_COUNT];

        IntStream.range(0, users.length).forEach(i -> {
            users[i] = new UserInstance(bathroom, i);
            users[i].start();
        });
    }
}
