package h3;

public class H3_main {
	
	static int[][] einheiten = {{50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
								new int[15]};
	
	static int input = 6279;
	
	public static void main( String[] args ) {
		
		for (int i = 0; i < 15; i++ ) {
			einheiten[1][i] = input / einheiten[0][i];
			input = input % einheiten[0][i];
			System.out.println( "" + einheiten[1][i]);
		}
	}

}
