import java.util.Scanner;

class login{
    boolean Login() {
             return true;
                   }}

class Patient{
                   void show() {
                    Scanner sc=new Scanner(System.in);
                    System.out.print("Enter your name:");
                    String a=sc.next();
             System.out.println("Patient as "+a+" details are showed");
    }
}

   class Appoint{
         void booking() {
                      Scanner sc=new Scanner(System.in);
                 System.out.print(" docter name: ");
                    String a=sc.next();
        System.out.println("Docter "+a+" Appointment have booked");
           }
    }


   class Medical{
          void view() {
            Scanner sc=new Scanner(System.in);
           System.out.print(" Patient name: ");
                    String a=sc.next();
             System.out.println(a+" records in medical are displayed :");  }
}

  class Notify{
          void send() 
          {
             Scanner sc=new Scanner(System.in);
           System.out.print(" Name of patient:");
           String a=sc.next();
           System.out.println("The total Hospital Pill aare payed by "+a);
       }}

public class backend {
 public static void main(String[] args) {

     login login = new login();

if (login.Login()) {
   new Patient().show();
    new Appoint().booking();
         new Medical().view();
     new Notify().send();
        }
    }
    
}
