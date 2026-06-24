import java.util.*;
public class array1{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		//array formation
		int numbers[] = new int[5];
		//taking numbers input in array(numbers)
		for(int i=0;i<5;i++){
			numbers[i]=sc.nextInt();
		}
		//taking no. to check in array
		System.out.print("Enter the number to find in array :");
		int num =sc.nextInt();
		//finding that no. and printing it's position
		int not=1;
		for(int i=0;i<5;i++){
			if(numbers[i]==num){
				System.out.printf("%d is in the %d-position of the array 'numbers'\n",num,i+1);
				not=num;
				break;
			}
		}
		if(not==1){
			System.out.printf("%d is not in array 'numbers'\n",num);
		}
		
	}
}