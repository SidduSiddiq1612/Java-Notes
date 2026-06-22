package Day15;

public class singlethread {
    static void task1(){

        try{
            Thread.sleep(5000);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("task1 completed");  
    }
    

    static void task2(){
      System.out.println("task2 completed");
    }

    static void task3(){
        System.out.println("task3 completed");
    }
    public static void main(String[] args) {
        System.out.println("task 1 started");
        task1();
        System.out.println("task 2 started");
        task2();
        System.out.println("task 3 started");
        task3();
    } 
}
