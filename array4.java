import java.util.*;
public class array4{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("How many Numbers you want to Enter :");
		int size =sc.nextInt();
		int arr[] = new int[size];
		for(int i=0;i<size;i++){
			System.out.print("Enter the Number :");
			arr[i]=sc.nextInt();
		}
		int yes=0;
		for(int i=0;i<size;i++){
			if(arr[i]>arr[i+1]){
				System.out.println("The Given numbers are not in asscending order");
				yes=1;
				break;
			}
		}
		if(yes==0){
			System.out.println("The Given numbers are in asscending order");
		}
	}
}