//Method Overloading:
    // Same methods name but differnt parameter

public class Demo {
 public static void main(String args[]){
    Student stu =new Student();
    //same methods diff by their parameters given -- method overloading
    stu.display();
    stu.display(76,"Senthuren");
    stu.display(90,67,95);
    stu.display();
    
 }
}

// Method Overloding -- real time example -- Banking
// I am withdrawing amt 1000
//     I have transfer through account (gpay)
//     I have atm card
//     Can do using challan

// 3 ways -- for same method(deposit)
//  Deposit(long mobileno) -->Gpay
//  Deposit(int accno,long mobileno,int pin) --> Atm card
//  Deposit(int accnoint data,String accname,String signature) --> Bank deposit(challan)
