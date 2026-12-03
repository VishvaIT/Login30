public class Teacher {
   public static void main(String args[]){
     Student obj=new Student();
        obj.display();
        String temp=obj.getCourse();
        //call inside the print -- return type of data() is int so we can call it inside the print statement
        System.out.println("Values : "+obj.data());
        //returning string value from getName() method and printing it
        System.out.println("Name : "+obj.getName());
         
        System.out.println("Is Enrolled : "+obj.isEnrolled());
        System.out.println("Course :"+temp);
        
   }
}
