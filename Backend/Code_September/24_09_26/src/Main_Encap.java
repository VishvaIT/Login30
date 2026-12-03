//Encapsulation

public class Main_Encap {
 public static void main(String args[]) {
  

  //can be accessed because it is public int employeeid=05;
//if i change to private means shows error"The field Employee.employeeid is not visible" --- private means it can be accessed only inside the same class
// System.out.println(obj.employeeid);

//access modifier --- private ,public 

//private is done for security purpose to access this we are using setter and getter


//Accessing the private variable how to use setter and getter ?
    // 1.We need to create a method  -- getter 
    // synatx 
    // public int getAge() 
    // {
    // return age;
    // }
    //2.Call the getter method with obj in main method instead of calling variable name

    Employee obj =new Employee();
    System.out.println(obj.getEmployeeId());
    System.out.println(obj.getName());
    System.out.println(obj.getMail());
    System.out.println(obj.getNum());
  
    
 }
 }

