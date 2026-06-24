import java.util.*;
public class entertill{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
        int psum=0;
		int nsum=0;
		int zsum=0;
		char l1='e';
		for(int i=1;;i++){
			System.out.print("Enter the Number :");
			int a=sc.nextInt();
			if(a>0){
				psum=psum+1;
			}
			else if(a<0){
				nsum=nsum+1;
			}
			else{
				zsum=zsum+1;
			}
			System.out.print("Type 'n' for next number and 'e' to end :");
			char sign=sc.next().charAt(0);
			if(sign==l1){
				System.out.printf("No. of Positive numbers is :%d\n",psum);
				System.out.printf("No. of negative numbers is :%d\n",nsum);
				System.out.printf("No. of Zeros Entered is :%d\n",zsum);
				break;
			}
		}
	}
}