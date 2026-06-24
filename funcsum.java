import java.util.*;
public class funcsum{
	public static void sum(int a,int b){
		int sum;
		sum=a+b;
		System.out.printf("The Sum two numbers is :%d\n",sum);
	}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two Numbers :");
		int x = sc.nextInt();
		int y = sc.nextInt();
		sum(x,y);
	}
}