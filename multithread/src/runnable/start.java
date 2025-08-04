
package runnable;

public class start {
    
     public static void main(String[] args) {

        // Create Runnable object
        Counter cunterOne = new Counter();
        Counter cunterTow = new Counter();

        // Wrap it in a Thread
        Thread threadOne = new Thread(cunterOne);
        Thread threadTow = new Thread(cunterTow);
        Thread threadThree = new Thread(new Counter());

        threadOne.start();
        threadTow.start();
        threadThree.start();

        System.out.println("Main Class is :" + Thread.currentThread().getName());

    }
     
}
