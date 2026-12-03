public class MainDemo {
     public static void main(String args[]){
        // String name="Vishva";
        // int num=05;
        // String str="154";
        // System.out.println(str+num); //joins both 1545

 

    //Here we are storing the int value in the string so we cant do any mathematical operation --- so we are usingg wrapper class for conversion

        // String into another required datatypes(primtive datatype) using wrapper class

        String str="151";
        //Integer -- wrapper class -- used to convert primitive data types into objects --- Java Collections like ArrayList,HashMap or HashSet and generic classes cant store primitive data types.they only accept object reference
        //parseInt --mconverting the string value to int
        int temp =Integer.parseInt(str);
        System.out.println(temp+1);
        //now it is doing mathematical operation adding 151+1 =152 

        //for float -- wrapper class for Float.parseFloat capital
        String str1="2.3";
        float a=Float.parseFloat(str1);
        System.out.println(a+2);

        //same can be done for double,boolean,Long

        String str2="true";
        boolean b=Boolean.parseBoolean("false");
        System.out.println(b);

        String str3="890007";
        long c=Long.parseLong(str3);
        System.out.println(c+678);


        String str4="3.456";
        double d=Double.parseDouble(str4);
        System.out.println(d + 34.987);


        //converting primitive to string
        int sum=450;
        String str5=String.valueOf(sum);
        System.out.println(str5+9);  //Now not added 450+9 = 4509
        //can find length of the string
        System.out.println(str5.length());

     }
}

