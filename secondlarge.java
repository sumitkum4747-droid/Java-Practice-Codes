import java.util.*;
public class secondlarge{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.print("How many no.s you want to enter :");
		int size =sc.nextInt();
		int arr[]=new int[size];
		for(int i=0;i<size;i++){
			System.out.print("Entre the Number :");
			arr[i]=sc.nextInt();
		}
		int largest=arr[0];
		for(int i=0;i<size;i++){
			if(arr[i]>largest){
				largest=arr[i];
			}
		}
		System.out.printf("The Largest no. is %d in the array\n",largest);
		int Slargest=0;
		for(int i=0;i<size;i++){
			if(arr[i]>=Slargest && arr[i]!=largest){
				Slargest=arr[i];
		    }
    	}
		if(Slargest==0){
			System.out.println("There is no 2nd Largest number in the array");
		}
		else{
		System.out.printf("The Second largest no. is %d in the array\n",Slargest);
		}
    }
}	
  
