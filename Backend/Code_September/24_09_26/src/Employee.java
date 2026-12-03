public class Employee {

    //Accessing the private variable how to use setter and getter ?
    // 1.We need to create a method  -- getter 
    // synatx 
    // public int getAge() 
    // {
    // return age;
    // }
    //2.Call the getter method with obj in main method instead of calling variable name
    

   private int employeeid=05;
   public int getEmployeeId(){     //getter method
    return employeeid;             //return the private variable stores the value
   }
   
   private String name="Senthuren";
   private String mail="vish@gamil.com";
   private long num=1234567890;

   public String getName(){
    return name;
   }
   public String getMail(){
    return mail;
   }
   public long getNum(){
    return num;
   }





}


// Task == name,mailId,mobile number