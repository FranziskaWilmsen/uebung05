package h2;

public class H2_main {

	public static void main (String[]args) {
		
		int n=236487;
		int digits=0;
		
		int []a = {0,0,0,0,0,0,0,0,0};
		
		int z=n;
		if (z==0) {
			digits = 1;
		} else {
				while (z>0) {
					digits++;
					z/=10;
				}
		}
		z=n;
		int index=8;
		if (z==0) {
			a[index]=0;
		} else {
			while (z>0) {
				a[index]= z % 10;
				z/= 10;
				index--;
			}
		}
		for (int i = 0; i < a.length; i ++) {
			System.out.print(a[i]);
			if (i<a.length-1) 
				System.out.print(" ");
		}
	}
}
