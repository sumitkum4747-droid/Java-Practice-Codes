import java.util.*;
public class reverse{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the No. :");
		int num = sc.nextInt();
		int i,digit,reverse=0;
		for(i=num;i>0;i=i/10){
			digit=i%10;
		reverse=reverse*10+digit;
		}
	System.out.printf("The Reverse of the No. is :%d\n", reverse);	
	}
}