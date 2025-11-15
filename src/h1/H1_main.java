package h1;

public class H1_main {
	
	static int[] myArray = {5, 6, 7, 10, 20, 9, 6, 4};
	static int[] Kopie = myArray.clone();
	
	
	public static void main( String[] args ) {
		
		for (int i = 0; i < myArray.length; i++ ) {			
			myArray[ i ] = Kopie[ myArray.length - i - 1 ];
			System.out.println( "" + myArray[i] );
		}
		
	}
	

}
