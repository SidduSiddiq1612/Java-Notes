package Day11;

public class throwsexample {
    static void divide() throws ArithmeticException{
        int a=10/0;
    }
    public static void main(String[] args) {
        try {
            divide();
            
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        
        
    }
    
}
