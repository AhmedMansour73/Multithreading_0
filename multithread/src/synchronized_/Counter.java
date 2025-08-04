package synchronized_;



public class Counter implements Runnable{
    private  int count = 0;

    @Override
    public void run(){
         startAPP();
    }
    
    
    private synchronized void startAPP(){
        for (int i = 1; i <=100; i++) {
            count++;
        }
        
    }
    
    public void getCount(){
        System.out.println( count );
    }
            
    
}
