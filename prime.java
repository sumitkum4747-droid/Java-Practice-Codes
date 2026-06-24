import java.util.*;
public class prime{
	public static void primecheck(int a){
		int sum=0;
		for(int i=a;i>0;i--){
			if(a%i==0){
				sum=sum+1;
			}
		}
		if(sum==2){
			System.out.printf("%d is a Prime Number\n",a);
		}
		else{
			System.out.printf("%d is not a Prime Number\n",a);
		}
	}
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Number :");
		int x=sc.nextInt();
		primecheck(x);
		sc.close();
	}
}