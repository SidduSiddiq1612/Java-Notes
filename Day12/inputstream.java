package Day12;
import java.io.FileInputStream;
import java.io.IOException;


public class inputstream {
    public static void main(String[] args) throws IOException{
        try{
           FileInputStream fis = new FileInputStream("student.txt");
           int data;
           while((data=fis.read())!=-1){
            System.out.print((char) data);
           } 
           fis.close();
        }
        catch(IOException e){
            System.out.println("problem read file");
        }

    }  
}
