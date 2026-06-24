import java.util.*;
public class Intersection {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("1st array");
        System.out.print("Enter the size of 1st Array :");
        int size1=sc.nextInt();
        int arr[]=new int[size1];
        for(int i=0;i<size1;i++){
            System.out.print("Enter the Number :");
            arr[i]=sc.nextInt();
        }
        System.out.println("2nd array");
        System.out.println("Enter the size of 2nd Array :");
        int size2=sc.nextInt();
        int arr1[]=new int[size2];
        for(int i=0;i<size2;i++){
            System.out.print("Enter the Number :");
            arr1[i]=sc.nextInt();
        }
        int big;
        if(size1>size2){
            big=size1;
        }
        else{
            big=size2;
        }
        
    }
}
