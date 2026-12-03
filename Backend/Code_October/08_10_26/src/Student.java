public class Student {
  public static void main(String args[]){

    StringBuilder  obj =new StringBuilder("Welcome ");
    //append -- inbuilt methods 
    obj.append("Login 360 ");
    obj.append(505);

    System.out.println(obj.capacity());

    //insert -- by index
    obj.insert(1, " Senthuren ");
    //can be modified
    System.err.println(obj);
    System.err.println(obj.charAt(5));
    //after the index meab=ns from 2 index the string is accessible
    System.out.println(obj.substring(2));

    System.out.println(obj.capacity());


// Buffer -- thread environment safe

    StringBuffer  obj =new StringBuffer("Welcome ");
    //append -- inbuilt methods 
    obj.append("Login 360 ");
    obj.append(505);
    
    System.out.println(obj.capacity());

    //insert -- by index
    obj.insert(1, " Senthuren ");
    //can be modified
    System.err.println(obj);
    System.err.println(obj.charAt(5));
    //after the index meab=ns from 2 index the string is accessible
    System.out.println(obj.substring(2));

    System.out.println(obj.capacity());
  }    

}
