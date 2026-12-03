public class Student {
 public static void main(String args[]){
    // String name="Senthuren";


    try{
        int sum=10;
        System.out.println("Sum: " +sum);
        int num=sum/0;   //runtime error -- stop here and throw to catch it will  not move to next line
        System.out.println(num);
        System.out.println(sum);
    }
    catch(ArithmeticException e){
        System.out.println(e.getMessage());
    }
    

    // try{
    //    String name=null;
    //    System.out.println(name.length());
    // }
    // catch(NullPointerException e){
    //    System.out.println(e.getMessage());
    // }

    //O/P:
    //    Cannot invoke "String.length()" because "name" is null   -- stored in e show proper message 
    //catch works only if the try block has error otherwise it will be silent
 }
}

// error  -- runtime error (logical mistake)
// String name=null;  //no double quotes -- Logical mistable because null means empty how it can have length
// Exception in thread "main" java.lang.NullPointerException: Cannot invoke "String.length()" because "name" is null
//         at Student.main(Student.java:5)


// Compile time error
// String name=1;
// Type mismatch: cannot convert from int to StringJava(16777233)


// Exception handling i java is a powerful mechanism that safeguards the normal flow of an application by intercepting and managing runtime errors(like division by zero,invalid array indices ,or missing files).
// It keep the program run smoothly



// There are many run times errors and types of exception 