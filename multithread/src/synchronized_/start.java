package synchronized_;

public class start {
     public static void main(String[] args) throws InterruptedException {
//      Each thread is working on its own count variable (different objects). So you'll get:
//        Counter cunterOne= new Counter();
//        Counter cunterTwo = new Counter();

//        cunterOne.start();
//         cunterTwo.start();
  
// To share counter between threads, the best way is:

        Counter counter = new Counter(); // shared object
        
        Thread threadOne = new Thread(counter);
        Thread threadTwo = new Thread(counter);
        
        threadOne.start();
        threadTwo.start();
            
        // ❗ Wait for both threads to finish
        threadOne.join();
        threadTwo.join();

        // ✅ Now getCount() will print the correct final value
        counter.getCount();  // Should print 200 (100 from each thread)
        
    }
}
