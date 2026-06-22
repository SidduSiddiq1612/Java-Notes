package Day12;
import java.io.FileWriter;
import java.io.IOException;
public class filewriter {
    public static void main(String[] args) throws IOException{
        FileWriter fw=new FileWriter("student.txt", true);
        fw.write("name: siddiq\n" );
        fw.write("course: java\n" );
        fw.write("marks: 70\n" );

        fw.write("name: kusuma\n" );
        fw.write("course: java\n" );
        fw.write("marks: 90\n" );
        fw.delete();


        fw.close();
        System.out.println("data written success");
    } 
}
