public class Demo {
   public static void main(String[] args) {
    // memory allocated -- staff && stored in special but display works
    Special sp=new Staff();   //Still no 100% because new for obj creation
    sp.display();

   }

//    100% abstraction is achieved by Special sp; --- only if it is this in real world problem
}

// For abstract class

// public class Demo {
//    public static void main(String[] args) {
//     //    Need to create object for Student not for teacher because of extends using

// //     Student stu=new student-----student cannot be resolved to a typeJava(16777218)
// // cannot find symbol
// //   symbol:   class student
// //   location: class Demo(errors(1): 5:21-5:28)();

//     Student stu = new Teacher();
// //Temporary reference(stu) but memory is teacher's -- override

//     stu.display();       //it is not 100% achievement but pattern is recognized

//    }
// }