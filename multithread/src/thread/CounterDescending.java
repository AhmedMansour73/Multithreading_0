package thread;

import java.util.logging.Logger;

/**
 *
 * @author Ahmed Mansour
 */
public class CounterDescending extends Thread {

    @Override
    public void run() {
        startAPP();
    }

    private void startAPP() {
        for (int i = 5; i >= 1; i--) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException ex) {
                Logger.getLogger("InterruptedException " + ex.getMessage());
            }
            System.out.println("Count: " + i + " thread is :" + Thread.currentThread().getName());
        }
    }

}
