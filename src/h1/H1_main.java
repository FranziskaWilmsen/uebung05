package h1;


public class H1_main {

	public static void main (String[]args) {
		
		int [] myArray = {5,6,7,10,9,1,5};
		
		for (int i = 0; i < myArray.length/2; i++ ) {
			int z = myArray [i];
			
			myArray [i]= myArray[myArray.length-1-i];
			myArray[myArray.length -1-i] = z;
		}
		for (int i = 0; i<myArray.length; i++) {
			System.out.print(myArray[i] + " ");
		}
	}
}
