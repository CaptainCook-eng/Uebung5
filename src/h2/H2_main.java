package h2;

public class H2_main {
	
	static int n = 3987, digits;
	static int a[] = new int[9];
	
	public static void main(String[] args) {
		
		String number = String.valueOf( n );
		digits = number.length();
		
		for ( int i = 9 - digits; i < 9; i++ ) {
				a[ i ] = number.charAt( i - 9 + digits ) - '0'; // In Java "0" - String, '0' - char (Unicode 48), 0 - int	
			}
		
		// um Ergebnis zu kontollieren
		for ( int i = 0; i < 9; i++ ) {
			System.out.println( "" + a[i] );
		}
		}
	}
	
