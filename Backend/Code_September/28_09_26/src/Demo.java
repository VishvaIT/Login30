import java.util.*;

public class Demo {
  public static void main(String args[]){
    Bank obj=new Bank();
    System.out.println("Before : "+obj.getaccountNo());
    //changing the value in the parameter -- using setter
    obj.setaccountNo(555);
    //using getter again get the updated value
    System.out.println("After : "+obj.getaccountNo());

    System.out.println("Before : "+obj.getaccountHolder());
    obj.setaccountHolder("Ravanan");
    System.out.println("After : "+obj.getaccountHolder());
    System.out.println("Before : "+obj.getMailId());
    obj.setMailId("rava@gamil.com");
    System.out.println("After : "+obj.getMailId());
    System.out.println("Before : "+obj.getMobileNo());
    obj.setMobileNo("0987654321");
    System.out.println("After : "+obj.getMobileNo());


    //Task
    System.out.println("Before : "+obj.getregno());
    obj.setregno(115231001);
    System.out.println("After : "+obj.getregno());

    System.out.println("Before : "+obj.getstname());
    obj.setstname("Vishnu");
    System.out.println("After : "+obj.getstname());

    System.out.println("Before : "+obj.getfmobilrNo());
    obj.setfmobileNo("987654321");
    System.out.println("After : "+obj.getfmobilrNo());

    System.out.println("Before : "+obj.getmail());
    obj.setmail("vishnu@gamil.com");
    System.out.println("After : "+obj.getmail());

    System.out.println("Before : "+obj.getaddress());
    obj.setaddress("Amzon Street");
    System.out.println("After : "+obj.getaddress());

    System.out.println("Before : "+ Arrays.toString(obj.getmarks()));
    //array update --n new int[]Before : [I@6b95977
// After : [I@7e9e5f8a
    obj.setmarks(new int[]{55,66,77,88,99});
    //adding Arrays.toString to avoid 
    System.out.println("After : "+ Arrays.toString(obj.getmarks()));
  }
}

//Task 
 //Student --->regno,studentname,fathermobileno,maidid,address
 //-->marks(70,45,76,23,34) use arrays

//  O/P:
//  Before : Vishva
// After : Vishnu
// Before : 0123453214
// After : 987654321
// Before : vish@gamil.com
// After : vishnu@gamil.com
// Before : desert Street
// After : Amzon Street
// Before : [70, 85, 45, 61, 55]
// After : [55, 66, 77, 88, 99]
