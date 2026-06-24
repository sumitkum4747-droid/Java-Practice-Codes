public class pattern6{
	public static void main(String args[]){
		int n=0;
		for(int i=1;i<=5;i++){
			for(int j=i;j>0;j--){
				if(n%2==0){
					System.out.print("1 ");
					n=n+1;
				}
				else{
					System.out.print("0 ");
					n=n+1;
				}
			}
			System.out.println();
		}
	}
}