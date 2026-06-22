package Day8;

public class encapsulation {

    public static void main(String[] args) {
        student s=new student();
        // s.id=-10;
        // s.name="hjson";
        // System.out.println(s.name);  
        s.setId(0);
        System.out.println(s.getId());

        s.setName("ram");
        System.out.println(s.getName());

    }
    
}

class student{

    //private fields
    private int id;
    private String name;

    //getter and setter
    public void setId(int id){

        if(id>0){
            this.id=id;
        }
        else{
            System.out.println("invalid id");
        }

    }

    public int getId(){
        return id;
    }

    public void setName(String name){
        this.name=name;
    }

    public String getName(){
        return name;
    }

}