import java.util.*;
import java.math.BigInteger;
public class cpower{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the X :");
		int x = sc.nextInt();
		System.out.print("Enter the Y :");
		int y = sc.nextInt();
		sc.close();
		int i;
		double result;
		for(i=0;i<x;i=i+1){
		result= Math.pow(x,i);
		if(result==y){
			System.out.printf("True\n%d^%d=%d\n", x,i,y);
			break;
		}
		}
	}
}