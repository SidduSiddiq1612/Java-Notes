package Day15;
import java.util.*;


public class mapsex {
    public static void main(String[] args) {
        HashMap<Integer, String> original=new HashMap<>();
        original.put(1, "apple");
        original.put(2, "orange");
        System.out.println(original);

        HashMap<Integer, String> clonedmap=new HashMap<>();
        System.out.println(clonedmap);
        clonedmap.putAll(original);
        System.out.println(clonedmap);
        System.out.println(original);

    }
    
}
