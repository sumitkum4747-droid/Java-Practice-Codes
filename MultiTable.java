import java.util.*;
public class MultiTable{
	public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
    System.out.print("Enter the No. whose table you want");
	int num = sc.nextInt();
    int multi=1,i;
    for(i=1;i<=10;i++){
		multi=num*i;
		System.out.printf("%d X %d = %d\n",num,i,multi);
		multi=1;
	}	
	}
}