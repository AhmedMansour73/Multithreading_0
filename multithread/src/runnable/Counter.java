package runnable;

import java.util.logging.Logger;

/**
 *
 * @author Ahmed Mansour
 */
// creating a custom thread class
public class Counter implements Runnable{
    
    // method, which is essential for a Thread to execute.
    @Override
    public void run(){
         startAPP();
    }
    
    
    private void startAPP(){
        for (int i = 1; i <= 5; i++) {
            try {
                Thread.sleep(500);
            } catch (InterruptedException ex) {
                Logger.getLogger("InterruptedException "+ ex.getMessage());
            }
            System.out.println("Count: " + i +" thread is :" +Thread.currentThread().getName());
        }
    }

    
    
}
