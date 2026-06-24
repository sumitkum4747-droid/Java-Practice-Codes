import java.util.*;
public class EvenOdd{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Number :");
		int num = sc.nextInt();
		int sum=0,i;
		for(i=num;i>0;i--){
			if(num%i==0){
				sum=sum+1;
			}
		}
		    if(sum==2){
				System.out.println("The Given No. is Prime");
			}
			else{
				System.out.println("The Given No. is NOT Prime");
            }				
		
	}
}