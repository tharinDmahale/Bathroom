/* *
 * Author: Tharin Deelaka Mahale
 * UoW ID: W1833548
 * IIT ID: 20200709
 * Module code: 6SENG006C
 * Unit: Coursework
 * Scenario: 3
 * */
package main.bathroom;

import java.util.Random;
import java.util.concurrent.Semaphore;

public final class BathroomInstance implements Bathroom {// Monitor class
    private final Semaphore stalls;

    public BathroomInstance(final int numberOfStalls) {
        this.stalls = new Semaphore(numberOfStalls);
    }

    public void lockStall() throws InterruptedException {
        this.stalls.acquire();
    }

    public void unlockStall() {
        this.stalls.release();
    }

    public int getAvailableStallCount() {
        return this.stalls.availablePermits();
    }

    public static void useStall() throws InterruptedException {
        Thread.sleep(((new Random().nextInt(5)) + 1) * 1000);
    }
}
