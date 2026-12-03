public class Student {
    int studentid=105;
    //o/p: ID :105
// StudentName : Senthuren

    // int studentid=0;  -- o/p: Student id is zero
    String StudentName="Senthuren";
    // String StudentName=null;  o/p: -- Student name is null

    public void DisplayStudent() throws Exception{   //no return --- throws is used in method level
        if(studentid==0){
            throw new ArithmeticException("Student id is zero");   //It will throw to the call place means try of another class   --  this message is assigned to catch of that class in e
        }
        System.out.println("ID :"+studentid);

        if(StudentName==null){
            throw new NullPointerException("Student name is null");
        }
        System.out.println("StudentName : "+StudentName);

    }
}
