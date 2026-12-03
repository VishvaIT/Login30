public class Demo {
  public static void main(String args[]){

    //which i am allocating memory -- new will be assigned  -->
    // Employee1 emp=new Employee2();  --->O/P:
    //   Employee 2...(Parent to child can be done)
    //Employee2 emp=new Employee1(); -->error child to parent cant be done
    // ..child can be found by using extend keyword
    Employee1 emp=new Employee2();
        emp.Task();
  }
}


//Method Overriding -->two different classes     inherits
// Same methods define 2 different classes
// based on the object call the method 



// error:
//  Employee2 emp=new Employee1();

// Type mismatch: cannot convert from Employee1 to Employee2Java(16777233)
// Employee1


// real time example:
//   1. Employee --> senior and junior(2 members)
//    Asign Task  -->junior task can be stored to junior 
//    but senior task cant be stored by junior

// 2.Banking sector:
    //  Issue in card 
    //  Main branch and two subbranch (Demo ,Employee1 and employee2) -->Link(same methods -- tells depends upon the tasks)
    //  Main branch told get from near by branch  
    //  Nearby branch --> card will be dispatch

// Method overriding --> achieves runtime polymorphism