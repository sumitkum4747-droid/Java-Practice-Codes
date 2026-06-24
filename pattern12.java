//hollow rohmbus
public class pattern12{
	public static void main(String args[]){
		for(int i=1;i<=5;i++){
			for(int j=5-i;j>0;j--){
				System.out.print(" ");
			}
			if(i==1 || i==5){
				for(int k=1;k<=5;k++){
					System.out.print("*");
				}
			}
			else{
				for(int l=1;l<=5;l++){
					if(l==1 || l==5){
						System.out.print("*");
					}
					else{
						System.out.print(" ");
					}
				}
			}
			
			System.out.println();
		}
	}
}