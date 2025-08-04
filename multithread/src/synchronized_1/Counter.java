package synchronized_1;

public class Counter{
    int count = 0;

    // add synchronized  to get 10000 , This makes sure only one thread at a time can run increment().
    public void increment() {
        count++;
    }
}
