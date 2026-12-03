package src;

public class Demo {
   public static void main(String[] args) {


    //Accesing the methods(behaviours)
    
    // A obj=new A();
    // obj.displayA();
    // obj.displayB();   //didplayB cant be printed because class B only inherits A so we need to create object for class B

    //link one class with another class using extends can access another class variable and method by creating one obj  

    // B obj=new B();
    // obj.displayA();
    // obj.displayB();



    //Accessing the properties(variables)

    B obj=new B();
    obj.displayA();
    System.out.println(obj.num);  //accesing the variable (int num=305); which is present on class A 
   } 
}
