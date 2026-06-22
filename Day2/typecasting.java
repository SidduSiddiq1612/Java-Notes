package Day2;

public class typecasting {
    public static void main(String[] args) {
    //implicit
    int a=10;
    double d=a;  //automatically no data loss
    System.out.println(a);
    System.out.println(d);

    byte q=2;
    float f=q;
    System.out.println(q);
    System.out.println(f);

    //explicit data loss
    double e=5.345;
    int v= (int)e;
    System.out.println(e);
    System.out.println(v);

    int t=65;
    char u=(char)t;
    System.out.println(t);
    System.out.println(u);


        
    }
    
    
}




//implicit/ widening  small to big 
//explicit/narrowing big to small

// byte short char int long float double