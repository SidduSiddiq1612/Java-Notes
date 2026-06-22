package Day3;

import java.util.Scanner;

public class conditionalstatements {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // System.out.print("enter age: ");
        // int age=sc.nextInt();
        
        // if(age>=18){
        //     System.out.println("eligible");
        // }
        // else if(age<0){
        //     System.out.println("invalid age");
        // }
        // else{
        //     System.out.println("not eligible");
        // }
        System.out.println("enter marks: ");
        float marks=sc.nextFloat();
        if(marks<0 || marks>100){
            System.out.println("invalid marks");
        }
        else if(marks>=90){
            System.out.println("GRADE A");

        }
        else if(marks>=80){
            System.out.println("GRADE B");

        }
        else if(marks>=70){
            System.out.println("GRADE C");

        }
        else if(marks>=60){
            System.out.println("GRADE D");

        }
        else if(marks>=50){
            System.out.println("GRADE E");

        }
        else{
            System.out.println("failed");
        }
 
    }

    
}
