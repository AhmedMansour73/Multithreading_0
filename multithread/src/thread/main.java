package thread;

public class main {

    public static void main(String[] args) {
        Counter cunterOne = new Counter();
        Counter cunterTwo = new Counter();

        CounterDescending counterDescendingOne = new CounterDescending();

        // All threads run concurrently (not in order), which is the nature of multithreading.
        cunterOne.start();
        cunterTwo.start();
        // join not affect cunterOne ,cunterTwo start before join
        counterDescendingOne.start();

        // Use join() to wait for all threads to finish
        try {

            counterDescendingOne.join();
  
        } catch (InterruptedException ex) {
            ex.getMessage();
        }
        
        // if you waint cunterOne, cunterTwo start after counterDescendingOne
        // cunterOne.start();
        // cunterTwo.start();
        
        
        System.out.println("Main Class is :" + Thread.currentThread().getName());

    }
}
