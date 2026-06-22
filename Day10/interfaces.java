package Day10;

public class interfaces {
    public static void main(String[] args) {
        vehicle v=new car();
        v.start();
        v.fuel();
    }
    
}

interface vehicle{
    abstract void start();
    void fuel();
}

class car implements vehicle{
    public void start(){
        System.out.println("car starts with key");
    }

    public void fuel(){
        System.out.println("car use deisel with key");
    }

}

class bike implements vehicle{
    public void start(){
        System.out.println("bike starts with kick");
    }

    public void fuel(){
        System.out.println("bike use petrol with key");
    }

}


