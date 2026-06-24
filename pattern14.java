public class pattern14{
	public static void main(String args[]){
		int n1=0,n2=0,n3=0,n4=0,n5=0;
		int a=0,b=0,c=0,d=0;
		for(int i=1;i<=5;i++){
			for(int k=5-i;k>0;k--){
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++){
			if(j==1){
				System.out.print(" 1");
				n1=1;
			}
            if(j==2){
				a=n1+n2;
				System.out.print(" "+a);
			}
			if(j==3){
				b=n2+n3;
				System.out.print(" "+b);
			}
			if(j==4){
				c=n3+n4;
				System.out.print(" "+c);
			}
			if(j==5){
			    d=n4+n5;
				System.out.print(" "+d);
			}
			}
			n2=a;
			n3=b;
			n4=c;
			n5=d;
			System.out.println();
		}
	}
}