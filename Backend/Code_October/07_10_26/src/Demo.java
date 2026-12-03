import java.util.*;
public class Demo {
    public static void main(String args[]){
        String name="Senthuren";
        for(int i=0;i<name.length();i++){
            //String value access index based -- inbuilt method
            System.out.println(name.charAt(i));
        }
       
        System.out.println("Next Method using For each loop");
    
        // //using for-each method
          for(char ch:name.toCharArray()){
            System.out.println(ch);
          }

                //  (or)

        // char [] temp=name.toCharArray();
        // for(char ch:temp){
        //     System.out.println(ch);
        // }

        // String to int

        // String str="1";
        // // using wrapper class
        // int num=Integer.parseInt(str);



         String str1="1234";  //it is in string word and i convert it into char array and store it
         char [] ch=str1.toCharArray();

         //using for each i want to convert the type for each(str to int possible) but (char to int not possible -- so we using valueOf to string and then to int)
         for(char t:ch){
            //  converting char to string and using parseInt converts too integer
          int i=Integer.parseInt(String.valueOf(t));
          System.out.println(i+1);

         }

        //  O/P:
        //     2
        //     3
        //     4
        //     5




         String content="Welcome to my world";  //want each word into separate string
        //  String to string arrays  -- using split built in
        String[] temp = content.split(" ");
        for(String s:temp){
            System.out.println(s);
        }

        // // O/P:
        //         Welcome
        //         to
        //         my
        //         world
         

    }

}
