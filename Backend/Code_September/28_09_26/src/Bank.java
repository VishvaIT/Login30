import java.lang.reflect.Array;

public class Bank {
    private int accountno=1005;
    private String accountHolder="Senthuren";
    private String mailId="senthur@gamil.com";
    private String mobileNo="908765432"; //Mobile should be String not long because abroad numbers will have gap between every digits which can be satisfied ony using String

    public int getaccountNo(){  //getter
        return accountno;
    }
    //setter will not return -- vlue will be parameter
    public void setaccountNo(int accno){
        accountno=accno;    //accno given inside the parameter
    }
    public String getaccountHolder(){
        return accountHolder;
    }
    public void setaccountHolder(String name){
        accountHolder=name;
    }
    public String getMailId(){
        return mailId;
    }
    public void setMailId(String mail){
        mailId=mail;
    }
    public String getMobileNo(){
        return mobileNo;
    }
    public void setMobileNo(String mobile){
        mobileNo=mobile;
    }

    //Task 
     private int regno=1155;
     private String stname="Vishva";
     private String fmobileNo ="0123453214";
     private String mail="vish@gamil.com";
     private String address="desert Street";
     private int[] marks={70,85,45,61,55};


     public int getregno(){
        return regno;
     }
     public void setregno(int rn){
        regno=rn;
     }

     public String getstname(){
        return stname;
     }
     public void setstname(String sn){
        stname=sn;
     }

     public String getfmobilrNo(){
        return fmobileNo;
     }
     public void setfmobileNo(String fn){
        fmobileNo=fn;
     }

     public String getmail(){
          return mail;
     }
     public void setmail(String m){
        mail=m;
     }

     public String getaddress(){
        return address;
     }
     public void setaddress(String add){
        address=add;
     }
 
     public int[] getmarks(){
        return marks;
     } 
     public void setmarks(int[] updatedmark){
        marks = updatedmark;
     }


}
