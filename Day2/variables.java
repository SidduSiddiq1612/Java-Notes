package Day2;

public class variables {
    //instance variables
    boolean a;
    //static variable / class variable
    static int b;
    public static void main(String[] args){
        //local variable
        int a=10;
        System.out.println(a);
        System.out.println(b);

        variables obj=new variables();
        System.out.println(obj.a);

        System.out.println(variables.b);
        System.out.println(obj.b);
  
    }
    
}

//datatype variable=value