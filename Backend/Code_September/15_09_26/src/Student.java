public class Student {
    //calling from another class example -- method calling from another class

    public void course(){
        System.out.println("Course method called");
    }
    public static void fee(){
        System.out.println("Fee method called");
    }
    String name="John";
    public String display(){
        //string must be returned from the method so we need to return a string value from this method.
        return name;

        //int type method -- return int value

    }
}
//To call the method we need to create an object of the class and then call the method using that object.