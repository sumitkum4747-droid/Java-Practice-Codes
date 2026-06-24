public class pattern10{
	public static void main(String args[]){
		//for loop for upper part
		int n=6;
		int n1=2;
		for(int i=1;i<5;i++){
			for(int j=1;j<=i;j++){
				System.out.print("*");
			}
			for(int k=1;k<=n;k++){
				System.out.print(" ");
			}
			n=n-2;
			for(int m=1;m<=i;m++){
				System.out.print("*");
			}
			System.out.println();
		}
		//for loop for lower part
		for(int a=3;a>=1;a--){
			for(int b=1;b<=a;b++){
				System.out.print("*");
			}
			for(int c=1;c<=n1;c++){
				System.out.print(" ");
			}
			n1=n1+2;
			for(int d=1;d<=a;d++){
				System.out.print("*");
			}
			System.out.println();
		}
	}
}