public class pattern5{
	public static void main(String args[]){
		int num=1;
		for(int i=1;i<=5;i++){
			for(int j=i;j>0;j--){
				System.out.print(num+" ");
				num=num+1;
			}
			System.out.println();
		}
	}
}