public class pattern9{
	public static void main(String args[]){
		//for loop for changing line
		for(int i=1;i<=5;i++){
			//for loop for space
			for(int j=5-i;j>0;j--){
				System.out.print(" ");
			}
			int n=i; //store the value of i to print in pattern
			//for loop for bacword counting 5 4 3 2 1
			for(int k=n;k>0;k--){
				System.out.print(k);
			}
			//for loop for forward counting 1 2 3 4 5
			for(int l=2;l<=n;l++){
				System.out.print(l);
			}
			System.out.println();
		}
	}
}