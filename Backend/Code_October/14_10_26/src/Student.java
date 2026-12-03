public class Student {
    public static void main(String args[]){
        //ArrayOutOfBound Exception

        // int[] arr=new int[2];
        // arr[0]=30;
        // arr[1]=20;
        // arr[2]=10;
        // System.out.println(arr[2]);

        // O/P: -- runntime error
        //   Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
        // at Student.main(Student.java:8)'
        // 


        // If try is there it should contains catch also  -- catch can be multiple times
        
        try{
            int[] arr=new int[2];
            arr[0]=30;
            arr[1]=20;
            arr[2]=10;
        }
        // catch(ArrayIndexOutOfBoundsException e){
        //     System.out.println(e.getMessage());
        // }

        // O/P:
        //    Index 2 out of bounds for length 2


        // catch(NullPointerException e){
        //     System.out.println(e.getMessage());
        // }

        // O/P:
            // Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
        // at Student.main(Student.java:23)


       
        catch(NullPointerException e){
            System.out.println(e.getMessage());
        }


         catch(Exception e){  //default exception it will handle all the exception not specific
            System.out.println(e.getMessage());

        }
        // O/P:Index 2 out of bounds for length 2
        finally{
            System.out.println("Completd");
        }
    }

}
