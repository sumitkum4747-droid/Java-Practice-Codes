import java.util.*;
public class remainder{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the A and B :");
		int A = sc.nextInt();
		int B = sc.nextInt();
		int i;
		int remain=0;
		for(i=A;i>0;i--){
			if(i%B==0){
				remain=A-i;
				break;
			}	
		}
		System.out.printf("The Remainder of %d/%d is :%d\n", A,B,remain);
	}
}