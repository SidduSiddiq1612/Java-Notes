package Day15;

public class multithreading {
    public static void main(String[] args) {
        task1 t1=new task1();
        task2 t2=new task2();

        t1.start(); //creating a new thread for task1
        t2.start(); //task 2

        
    }

    
}
// class Thread{
//     void run(){

//     }
// }

class task1 extends Thread{
    public void run(){
        for (int i = 1; i <=3; i++) {
            System.out.println("task1 running" +Thread.currentThread().getName());
            
        }
    }
}

class task2 extends Thread{
    public void run(){
        for (int i = 1; i <=3; i++) {
            System.out.println("task2 running" +Thread.currentThread().getName());
            
        }

    }
}
