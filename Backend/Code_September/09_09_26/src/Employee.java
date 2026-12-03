public class Employee {
  int id=105;
  String employeename="Senthuren";
  double salary =200.0d;
  static String companyName="INfosysis";
  String address="Bangalore";
  public static void companyDetails(){
    System.out.println("Company Name : "+companyName);
  }
  public void employeeDetails(){
    System.out.println("Employee Namme : "+employeename);
    System.out.println("ID :"+id);
    System.out.println("Salary : "+salary);
  }
}
// public void display(int a){
//     System.out.println("Display method with parameter : "+ a);
//   }

// public class Employee {
//   public static void companyDetails(){
//     System.out.println("Company Name: Senthuren Technologies");
//   }
//   public void employeeDetails(){
//     System.out.println("Employee Name: Senthuren");
//     System.out.println("Employee ID: 12345");
//     System.out.println("Employee Designation: Software Engineer");
//     System.out.println("Employee Salary: $100,000");
//   }
// }


// Task 
//Create an Employe class
//-->Static method companyDetails() --> display company name
//-->Normal method employeeDetails() --> display employee name,ID and salary
//-->Create an EmployeeApp class to access both methods
