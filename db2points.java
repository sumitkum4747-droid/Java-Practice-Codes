import java.util.*;
import java.math.BigInteger;
public class db2points{
	public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
System.out.print("Enter the co-ordinates of First point :");
int x1 = sc.nextInt();
int y1 = sc.nextInt();
System.out.print("Enter the co-ordinates of Second point :");
int x2 = sc.nextInt();
int y2 = sc.nextInt();
double distance;
int inner;
inner = (x1-x2)*(x1-x2)+(y1-y2)*(y1-y2);
distance = Math.sqrt(inner);
System.out.printf("Distance b/w two given points is :%d\n", distance); 	
	}
}