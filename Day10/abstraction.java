package Day10;

public class abstraction {
    public static void main(String[] args) {
        vehicle v=new car();
        v.start();
        v.fuel();

        vehicle v1=new bike();
        v1.start();
        v1.fuel();
    }
    
}

abstract class vehicle{
    abstract void start();

    //concrete method
    void fuel(){
        System.out.println("vehcle need fuel");
    }
}

class car extends vehicle{
    void start(){
        System.out.println("car use deisel");
    }
}

class bike extends vehicle{
    void start(){
        System.out.println("bike use deisel");
    }
}
