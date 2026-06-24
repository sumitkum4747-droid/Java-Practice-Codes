import java.util.*;
public class closest{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Number :");
		int num = sc.nextInt();
		System.out.print("Enter the through which closest no. is divisible :");
		int cdiv = sc.nextInt();
		int i,closest;
		for(i=num;i>0;i--){
			if(i%cdiv==0){
				System.out.printf("%d is a closest Number", i);
				break;
			}
		}
		
	}
}