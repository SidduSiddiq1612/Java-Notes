package Day9;

public class multilevel {
    public static void main(String[] args) {
        child c=new child();
        // c.showparentdetails();

        // parent p=new child();
        // p.house();
    }
}

class grandparent{

    public grandparent() {
        System.out.println("grand parent constructor");
    }
    
    
    int land=5;
    void house(){
        System.out.println("grandarent house");
    }
}
class parent extends grandparent{
    public parent() {
        super();
        System.out.println("parent constructor");
    }
    int land=15;
    int money=100000;
    void car(){
        System.out.println("paents car");
    }
    @Override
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
    public child() {
        super();
        System.out.println("child constructor");
    }
    int land=25;
    void bike(){
        System.out.println("childs car");
    }
    @Override
    void house(){
        System.out.println("child house");
    }
}