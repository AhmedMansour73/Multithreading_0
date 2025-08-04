package thread;

public class main {

    public static void main(String[] args) {
        Counter cunterOne = new Counter();
        Counter cunterTow = new Counter();

        CounterDescending counterDescendingOne = new CounterDescending();

        // All threads run concurrently (not in order), which is the nature of multithreading.
        cunterOne.start();
        cunterTow.start();
        // join not affect cunterOne ,cunterTow start before join
        counterDescendingOne.start();

        // Use join() to wait for all threads to finish
        try {

            counterDescendingOne.join();
  
        } catch (InterruptedException ex) {
            ex.getMessage();
        }
        
        // if you waint cunterOne, cunterTow start after counterDescendingOne
        // cunterOne.start();
        // cunterTow.start();
        
        
        System.out.println("Main Class is :" + Thread.currentThread().getName());

    }
}
