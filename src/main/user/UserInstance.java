/* *
 * Author: Tharin Deelaka Mahale
 * UoW ID: W1833548
 * IIT ID: 20200709
 * Module code: 6SENG006C
 * Unit: Coursework
 * Scenario: 3
 * */
package main.user;

import main.bathroom.Bathroom;
import main.bathroom.BathroomInstance;

public final class UserInstance implements User, Runnable {
    private final BathroomInstance bathroom;
    private final int number;
    private final Thread thread;

    public UserInstance(final Bathroom bathroom, final int number) {
        this.bathroom = (BathroomInstance) bathroom;
        this.number = number;
        this.thread = new Thread(this, this.toString());
    }

    @Override
    public String toString() {
        return String.format("{%s:%d}", this.getClass().getSimpleName(), this.number);
    }

    @Override
    public void run() {
        try {
            final String userName = this.thread.getName();

            this.bathroom.lockStall();
            System.out.printf("The %s went into a stall, locked and now occupies it. The number of available stalls is %d.%n",
                    userName, this.bathroom.getAvailableStallCount());
            BathroomInstance.useStall();
            this.bathroom.unlockStall();
            System.out.printf("The %s has finished using the stall, unlocked and vacated it. The number of available stalls is %d.%n",
                    userName, this.bathroom.getAvailableStallCount());

        } catch (final InterruptedException interruptedException) {
            System.err.printf("%s: %s: %s%n",
                    Thread.currentThread().getName(), interruptedException.getMessage(), interruptedException.getCause());
        }
    }

    public void start() {
        this.thread.start();
    }
}
