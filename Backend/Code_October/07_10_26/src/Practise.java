import java.util.*;
public class Practise {

    public static void main(String args[]){
    //  substring()
    String sentence="employee4 an3 I1 am2";
//    output -- I am an employee
     String[] sen=sentence.split(" ");
     
     Arrays.sort(sen,(a,b) -> {
        int num1=a.charAt(a.length() - 1) -'0';
        int num2=b.charAt(b.length()-1) -'0';
        return num1-num2;

     });

     for(String word:sen){
        System.out.println(word.substring(0,word.length()-1)+" ");
     }

    }
}
