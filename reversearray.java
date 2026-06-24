import java.util.*;
public class reversearray{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("How many no.s you want to enter :");
		int size=sc.nextInt();
		int arr[]=new int[size];
		for(int i=0;i<size;i++){
			System.out.print("Enter the Number :");
			arr[i]=sc.nextInt();
		}
		int arr2[]=new int[size];
		for(int i=0;i<size;i++){
			int q=size-(i+1);
			arr2[i]=arr[q];
		}
		System.out.println("Reversed array is :");
		System.out.print("{");
		for(int i=0;i<size;i++){
			System.out.printf(" %d",arr2[i]);
		}
		System.out.print("}");
	}
}