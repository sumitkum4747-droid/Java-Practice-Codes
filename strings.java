import java.util.*;
public class strings{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Entre the First Name :");
        String firstname = sc.nextLine();
        System.out.print("Enter the Last Name :");
        String lastname = sc.nextLine();
        String fullname=firstname+" "+lastname;
        System.out.println("Your Name is :"+fullname);
        int Lname=fullname.length()-1;
        System.out.println("The Size of Name is :"+Lname);
         System.out.println("Characters");
        for(int i=0;i<=Lname;i++){
            System.out.println(fullname.charAt(i));
        }
    }
}
