import java.util.*;
public class funcPrac{
	public static void printMyName(String name){
		System.out.printf("My Name is :%s\n",name);
	}
public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter your Name :");
	String name = sc.next();
	printMyName(name);
}
}