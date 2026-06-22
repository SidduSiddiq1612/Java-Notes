package Day6;
import java.util.Scanner;
public class twodarray {

    //int[][] arr= new int[2][3];
    // int[][] arr= {
    //     {10,20,30},
    //     {40,50,60}
    // };
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter elements:");
        int[][][] arr=new int[2][3][3];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                for(int k=0;k<arr[i][j].length;k++){
                    arr[i][j][k]=sc.nextInt();

                }
                

            }

        }
        System.out.println("the 2d arrays : ");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                for(int k=0;k<arr[i][j].length;k++){
                    System.out.println(arr[i][j][k]);

                }
                System.out.println();
            }
            System.out.println();
        }
        
    
    }
}
