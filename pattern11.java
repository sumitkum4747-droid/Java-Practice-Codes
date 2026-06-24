public class pattern11{
	public static void main(String args[]){
		int n=3;
		int n1=1;
		int udot=1;
		int ddot=5;
		//loop for upper body
		for(int i=1;i<5;i++){
			for(int j=1;j<=n;j++){
				System.out.print(" ");
			}
			for(int k=1;k<=udot;k++){
				System.out.print("*");
			}
			udot=udot+2;
			for(int l=1;l<=n;l++){
				System.out.print(" ");
			}
			n=n-1;
			System.out.println();
		}
		//loop for lower body
		for(int a=1;a<4;a++){
			for(int b=1;b<=n1;b++){
				System.out.print(" ");
			}
			for(int c=1;c<=ddot;c++){
				System.out.print("*");
			}
			ddot=ddot-2;
			for(int d=1;d<=n1;d++){
				System.out.print(" ");
			}
			n1=n1+1;
			System.out.println();
	    }
    }
}