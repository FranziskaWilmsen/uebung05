package p3;

public class P3_main_a {
	
	public static void main (String[]args) {
		
		int [][] matrix = {{1, 2, 3},
						  {4, 5, 6},
						  {7, 8, 9}};
		
		// a):Alles +1
		for (int i = 0; i < 3; i++) {       
			
			for (int j = 0; j < 3; j++) {  
		        matrix[i][j] += 1;  
		        System.out.print(matrix [i][j] + " ");
		        
			} System.out.println();
		}
		
		// b) Summe aus allen
		// c) Zeile 1 wird zu Spalte 3
	}
}
