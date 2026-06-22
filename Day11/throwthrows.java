package Day11;

public class throwthrows {
    static void checkage(int age) throws ArithmeticException{
        if(age<18){
            throw new ArithmeticException("not eligible");
        }
        System.out.println("eligible");
    }

    public static void main(String[] args) {
        try {
            checkage(36);
            
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
    
}
