import java.util.*;
public class fibonaci{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Upto no. of times to print :");
		int n=sc.nextInt();
		int n1=1;
		int n2=2;
		System.out.printf(" %d %d",n1,n2);
		int n3;
		for(int i=1;i<=n-2;i++){
			n3=n2+n1;
			System.out.printf(" %d",n3);
			n1=n2;
			n2=n3;
		}
	}
}