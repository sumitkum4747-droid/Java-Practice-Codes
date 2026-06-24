import java.util.*;
public class array3{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("How many no.s you will Enter :");
		int size =sc.nextInt();
		//making array
		int arr[] = new int[size];
		//taking input in array
		for(int i=0;i<size;i++){
			System.out.print("Enter the Number :");
			arr[i]=sc.nextInt();
		}
		int max=arr[0];
		int min=arr[0];
		//checking minimum and maximum
		for(int i=0;i<size;i++){
			if(arr[i]<min){
				min=arr[i];
			}
			if(arr[i]>max){
				max=arr[i];
			}
		}
		System.out.println("The maximum among all is :"+max);
		System.out.println("The minimum among all is :"+min);
	}
}