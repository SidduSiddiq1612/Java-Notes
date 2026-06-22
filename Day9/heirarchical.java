package Day9;

public class heirarchical {
    public static void main(String[] args) {
        child1 c1=new child1();
        c1.property();
        c1.business();
        System.out.println(c1.money);

        parent p=new child1();
        p.property();

        p=new child2();
        p.property();
        
    }
    
}

class parent{
    int money=1000000;
    void property(){
        System.out.println("parent property");
    }
}

class child1 extends parent{
    void business(){
        System.out.println("child1 business");
    }
    void property(){
        System.out.println("child1 property");
    }
}

class child2 extends parent{
    void job(){
        System.out.println("child2 job");
    }

    void property(){
        System.out.println("child2 property");
    }
}