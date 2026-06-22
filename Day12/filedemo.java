package Day12;
import java.io.File;
import java.io.IOException;

public class filedemo {
    public static void main(String[] args) throws IOException  {
        try{
            File f=new File("student.txt");

            //properties
            System.out.println("file name: " +f.getName());
            System.out.println("file name: " +f.getAbsolutePath());
            System.out.println("file length: " +f.length());

            if(f.createNewFile()){
                System.out.println("file is created");
            }
            else{
                System.out.println("file is alraedy exist");
            }
            f.delete();
        }
        catch(IOException e){
            System.out.println("problem in file");
        }
        

    }

    
}
