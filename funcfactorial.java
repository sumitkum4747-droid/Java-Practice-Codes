import java.util.*;
public class funcfactorial{
	public static void factorial(int a){
		if(a<0){
			System.out.println("Enter Only whole Numbers or +ve Numbers");
		}
		else{
		int fact=1;
		for(int i=a;i>0;i--){
			fact=fact*i;
		}
		System.out.printf("The Factorial of a given no. is :%d\n",fact);
	}
}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Number for Factorial :");
		int x = sc.nextInt();
		factorial(x);
	}
}