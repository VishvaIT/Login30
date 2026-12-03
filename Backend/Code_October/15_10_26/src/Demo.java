public class Demo {
      public static void main(String[] args) {

        //Object creation  -- if the studentid is 0 whether it wil handle with diff classes
          Student s=new Student();

          try{
             s.DisplayStudent();
          }
          catch(Exception e){
            System.err.println(e.getMessage());
          }
      }
}
