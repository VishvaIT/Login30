public class Senthuren {
   
    public static void main(String args[]){
        //object is created in Student class name because the display method is in Student class 
        Student obj = new Student();
        obj.display();
        obj.data();
        Student.getMessage();    //static menthod no bject is created because static method can be called by class name(Student) directly
    }

}
