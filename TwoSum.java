//about this code: 1stInput-1,2,3,4,5(Any 5 int no.s), 2ndInput-7 || Output-{2,3}
import java.util.*;
public class TwoSum{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		for(int j=0;j<5;j++){
			arr[j]=sc.nextInt();
		}
		System.out.print("Enter the number which is to be checked :");
		int num =sc.nextInt();
		int sum=0;
		for(int i=0;i<5;i++){
			sum=arr[i]+arr[i+1];
			if(sum==num){
				System.out.printf("{%d,%d}\n",i,i+1);
				break;
			}
		}
		
	}
}