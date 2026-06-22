package Day16;


public class Synchronization {
    public static void main(String[] args) throws Exception {
        counter c=new counter();
        //lambda expression
        Thread t1=new Thread(()->{
            for(int i=1;i<=1000;i++){
                c.increment();
            }
        });

        Thread t2=new Thread(()->{
            for(int i=1;i<=1000;i++){
                c.increment();
            }
        });

        t1.start();
        t2.start();
        
        t1.join();
        t2.join();
        System.out.println(c.count);
    }
    
}

class counter{
    int count=0;
    //synchronized method
    synchronized void increment(){
        count++;
    }
}