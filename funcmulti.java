import java.util.*;
public class funcmulti{
	public static void multiply(int a,int b){
		int multi=a*b;
		System.out.printf("The Multiplication of both no.s :%d\n",multi);
	}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter two Int Numbers :");
		int x=sc.nextInt();
		int y=sc.nextInt();
		multiply(x,y);
	}
}