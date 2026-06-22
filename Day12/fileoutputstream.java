package Day12;
import java.io.FileOutputStream;
import java.io.IOException;
public class fileoutputstream {
    public static void main(String[] args) throws IOException{
        FileOutputStream fos=new FileOutputStream("student.txt", true);
        String msg="hello welcome to java";
        fos.write(msg.getBytes());
        fos.close();
        System.out.println("data written");

    }
    
}
