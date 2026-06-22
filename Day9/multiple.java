package Day9;

public class multiple {
    public static void main(String[] args) {
        C call=new C();
        call.show();
    }
    
}

class A{
    void show(){
        System.out.println("class A show");
    }
}

class B{
    void show(){
        System.out.println("class B show");
    }
}

// class C extends A, B{
    
// }
