public class pattern8{
	public static void main(String args[]){
		for(int i=1;i<=5;i++){
			for(int k=5-i;k>0;k--){
				System.out.print(" ");
			}
			int n=i;
			for(int j=i;j>0;j--){
				System.out.printf(" %d",n);
			}
			System.out.println();
		}
	}
}