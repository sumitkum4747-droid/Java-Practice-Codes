import java.util.*;
public class power{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Number entered by User1 :");
		int u1=sc.nextInt();
		System.out.print("Number entered by User2 :");
		int u2=sc.nextInt();
		int result=1;
		for(int i=u2;i>0;i--){
			result=result*u1;
		}
		System.out.printf("The Result is :%d\n",result);
	}
}