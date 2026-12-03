package Hierarchical;

public class Main {
public static void main(String args[]){
    I obj1=new I();
    System.out.println("I class Object : "+obj1.amount);
    obj1.totalAmount();
    E obj2=new E();
    System.out.println("E class object : "+obj2.amount);
    obj2.totalAmount();
    R obj3=new R();
    System.out.println("R class Object : "+obj3.amount);
    obj3.totalAmount();

}
}

//Real Time Example -- Banking  
//Brach -- Bangalore and i opened account there  If i have queries in y account whether i can ask in coimbatore branch or salen branch --IDFC (can be accessed any where in the global at keeping one centralized)