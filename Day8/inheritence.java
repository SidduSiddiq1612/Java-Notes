package Day8;

public class inheritence {
    public static void main(String[] args) {
        // parent p=new parent();
        // System.out.println(p.money);
        // p.house();
        child c=new child();
        c.bike();
        c.house();
        System.out.println(c.money);


        parent p=new child();
        p.house();
        //p.bike();

    }
    
}

class parent{
    int money=100000;
    void house(){
        System.out.println("parents house");
    }
    
}
class child extends parent{
    // void house(){
    //     System.out.println("childs house");
    // }
    void bike(){
         System.out.println("childs bike");

    }


}