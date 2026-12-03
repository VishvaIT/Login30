public class Student {

    //Multilevel Inheritance
 public static void main(String args[]){
    C obj=new C();
    obj.viewA();
    System.out.println("Variable declared of A : " +obj.a);
    obj.viewB();
    System.out.println("Variable declared B : "+obj.b);
    obj.view3();
    System.out.println("Variable declared by C : "+obj.c);


 }
}

// Real time Example :(Employee based or banking based)
//  client --> manager --> Team Lead --> Developer  (here developer requires all details from each departements -- Like Multilevel )