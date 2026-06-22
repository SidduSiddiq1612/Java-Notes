package Day8;

public class multilevel {
    public static void main(String[] args) {
        child c=new child();
        c.showparentdetails();

       
    }
}

class grandparent{
    int land=5;
    void house(){
        System.out.println("grandarent house");
    }

}
class parent extends grandparent{
    int land=15;
    int money=100000;
    void car(){
        System.out.println("paents car");
    }
    void house(){
        System.out.println("parent house");
    }

    void showparentdetails(){
        System.out.println(land);
        System.out.println(super.land);
        super.house();

    }

}
class child extends parent{
    int land=25;
    void bike(){
        System.out.println("childs car");
    }

    void house(){
        System.out.println("child house");
    }

}