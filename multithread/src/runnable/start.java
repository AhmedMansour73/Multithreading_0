
package runnable;

public class start {
    
     public static void main(String[] args) {

        // Create Runnable object
        Counter cunterOne = new Counter();
        Counter cunterTwo = new Counter();

        // Wrap it in a Thread
        Thread threadOne = new Thread(cunterOne);
        Thread threadTwo = new Thread(cunterTwo);
        Thread threadThree = new Thread(new Counter());

        threadOne.start();
        threadTwo.start();
        threadThree.start();

        System.out.println("Main Class is :" + Thread.currentThread().getName());

    }
     
}
