package Day11;

public class throwexample {
    public static void main(String[] args) {
        try {
            int age=15;
            if(age<18){
                throw new ArithmeticException ("not eligible");
            }
            
        }
        catch (ArithmeticException e) {
            //System.out.println(e.toString());
            e.printStackTrace();

        }
        
        System.out.println("program continue");
    }
    
}
