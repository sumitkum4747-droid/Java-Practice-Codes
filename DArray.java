import java.util.*;
public class DArray{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of Rows & Columns :");
        int m=sc.nextInt();
        int n=sc.nextInt();
        int arr[][]=new int[m][n];
        System.out.println("Enter the Values of Matrix");
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print("Enter the Number :");
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.printf("%d ",arr[i][j]);
            }
            System.out.println();
        }
        System.out.println("Printing the main intension to write this code");
        int i=0;
        int j=0;
        for(;j<=n-1;j++){
            System.out.print(arr[i][j]+" ");
        }
        j=n-1;
        i=i+1;
        for(;i<=m-1;i++){
            System.out.print(arr[i][j]+" ");
        }
        i=m-1;
        j=j-1;
        for(;j>=0;j--){
            System.out.print(arr[i][j]+" ");
        }
        i=i-1;
        for(;i>0;i--){
            System.out.print(arr[i][j]+" ");
        }
        j=j+1;
        for(;j<=n-2;j++){
            System.out.print(arr[i][j]+" ");
        }
        j=n-2;
        i=i+1;
        for(;j>=1;j--){
            System.out.print(arr[i][j]+" ");
        }
    }    
}