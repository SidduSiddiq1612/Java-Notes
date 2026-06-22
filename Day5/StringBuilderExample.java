package Day5;

public class StringBuilderExample {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java");
        StringBuffer bfr = new StringBuffer();

        System.out.println(bfr.capacity());


        
        System.out.println(sb.length());
        System.out.println(sb.capacity());

        sb.append("programs");
        System.out.println(sb);

        //append insert reverse replace length capacity delete
        sb.insert(0, "hi");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);

        sb.replace(0 , 7, "siddiq");
        System.out.println(sb);

        

        sb.capacity();
        System.out.println(sb);
        sb.delete(0,9);
        System.out.println(sb);

        



    }

}
