public class Student {

    //creating same method name but diff parameter -- method Overloading

   public void display(){ //0 parameter
    System.out.println("No Parameter");
   }
   public void display(int regno){ //1 parameter
    System.out.println("RegNo : "+regno);
   }
   public void display(int regno,String name){  //2 parameter
    System.out.println("RegNo : "+regno);
    System.out.println("Name : "+name);
   }
   public void display(int mark1,int mark2,int mark3){ //3 parameter
    System.out.println("Mark1 : "+mark1);
    System.out.println("Mark2 : "+mark2);
    System.out.println("Mark3 : "+mark3);
   }
}
