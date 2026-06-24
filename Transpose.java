import java.util.*;
public class Transpose {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no. of the Rows :");
        int m=sc.nextInt();
        System.out.print("Enter the no. of columns :");
        int n=sc.nextInt();
        int arr[][]=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print("Enter the Number :");  
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("Transpose of a given matrix");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.printf("%d ",arr[j][i]);
            }
            System.out.println();
        }
    }
}
