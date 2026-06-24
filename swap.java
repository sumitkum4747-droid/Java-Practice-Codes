import java.util.*;
public class swap{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the 1st Number :");
		int a = sc.nextInt();
		System.out.print("Enter the 2nd Number :");
		int b = sc.nextInt();
		int c;
		c=a;
		a=b;
		b=c;
		System.out.printf("The 1st Number after swap is :%d\n", a);
		System.out.printf("The 2nd Number after swap is :%d\n", b);	
	}
}