package Day12;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class bufferwriter {
    public static void main(String[] args) throws IOException{
        BufferedWriter bw=new BufferedWriter(new FileWriter("student.txt", true));
        bw.write("buffered exAPMLE");
        bw.newLine();
        bw.write("java files");
        bw.newLine();

        bw.write("buffered writert exAPMLE");
        bw.newLine();
        bw.write("java files");
        bw.close();

        


        System.out.println("successfully written");



    }
    
}
