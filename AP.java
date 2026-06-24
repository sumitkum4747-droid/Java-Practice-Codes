import java.util.*;
public class AP{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Number of Term :");
		int nterm = sc.nextInt();
		System.out.print("Enter the difference b/w two terms  :");
		int d = sc.nextInt();
		int termv=2,i;
		for(i=nterm;i>0;i--){
			termv=termv+d;
		}
	System.out.printf("The %dth term of Given AP is :%d", nterm,termv);	
	}
}