package Day15;

public class RunnableExample {
    public static void main(String[] args) {
        Thread t1=new Thread(new mytask());
        Thread t2=new Thread(new mytask());


        t1.start();
        t2.start();
        
    }
}

class mytask implements Runnable{
    public void run(){
        System.out.println("task running by" +Thread.currentThread().getName());
    }

}
