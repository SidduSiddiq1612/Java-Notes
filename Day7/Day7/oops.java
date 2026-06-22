package Day7;
// public class oops {

//     public static void main(String[] args) {
//         students s1=new students();
//         s1.id=100;
//         s1.name="ram";
//         s1.city="hyd";
//         s1.marks=65;
//         s1.dispaly();

//         students s2=new students();
//         s2.id=101;
//         s2.name="shyam";
//         s2.city="ap";
//         s2.marks=62;
//         s2.dispaly();

//         students s3=new students();
//         s3.dispaly();

//     }
    
// }


class students{
    //fields
    int id;
    String name;
    String city;
    int marks;

    //default constructor
    students(){
        id=100;
        name="hi";
    }

    //parameterized constructor
    students(int id, String name, String city){
        this.id=id;
        this.name=name;
        this.city=city;

    }

    students(int id, String name, String city, int marks) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.marks = marks;
    }

    void dispaly(){
        System.out.println(id +" " +name +" " +city);
    }


}


public class oops{
    public static void main(String[] args) {
        students s1=new students();
        s1.dispaly();

        students s2=new students(134, "shyam", "banglore");
        s2.dispaly();

        students s3=new students(120,"hari", "delhi", 45);
        s3.dispaly();

    }
}


