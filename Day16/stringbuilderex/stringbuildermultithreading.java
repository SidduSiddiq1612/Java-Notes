package Day16.stringbuilderex;

public class stringbuildermultithreading {
    public static void main(String[] args) throws Exception {
        StringBuilder sb=new StringBuilder();
        
        Thread t1=new Thread(new Runnable(){
            public void run(){
                for(int i=1;i<=50;i++){
                    sb.append("A");
                    Thread.yield();
                }
            }
        });
        

        Thread t2=new Thread(new Runnable(){
            public void run(){
                for(int i=1;i<=50;i++){
                    sb.append("B");
                    Thread.yield();
                }
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(sb.length());
        
    }
    
}


