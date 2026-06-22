package Day9;

public class polymorphism {
    public static void main(String[] args) {
        // calculator call=new calculator();
        // System.out.println(call.add(4.5,5.2));
        animal a=new animal();
        a.sound();

        animal a1=new cat();
        
        a1.sound();

    }
    
}

// class calculator{
//     int add(int a, int b){
//         return a+b;
//     }
//     double add(double a, double b){
//         return a+b;
//     }
//     int add(int a, int b, int c){
//         return a+b+c;
//     }

// }

class animal{
    void sound(){
        System.out.println("animal sounds");
    }
}

class dog extends animal{
    void sound(){
        System.out.println("dog bow bow");
    }

}

class cat extends animal{
    void sound(){
        System.out.println("cat meow sounds");
    }

}