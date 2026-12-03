public class DemoMain {
    public  void display(){
        System.out.println("Display method called");
    }
    public static void data(){
        System.out.println("Data method called");
    }
    public static void main(String args[]){
        DemoMain e=new DemoMain();   //object creation
        e.display();
        DemoMain.data();  //static method calling directly by class name

        //method is created in another class and we are calling that method from this class.
        Student obj=new Student();
        obj.course();

        //static method calling from another class
        Student.fee();
        String temp =obj.display(); //non static method calling from another class -- String method -- return -- store in a variable temp
        obj.display();
        System.out.println("Name is: "+temp); //printing the value returned from the method


        //Constructor calling from another class --Vishva()
        //Vishva obj1; --- reference
        //obj1=new Vishva(); --- memory allocated -- object created.
        //If you only has reference then the constructor wont be calles because memory is not allocated.

        // Vishva obj1=new Vishva();  //constructor is automatically called when an object is created

        Vishva obj1=new Vishva(100);  
    }

}
