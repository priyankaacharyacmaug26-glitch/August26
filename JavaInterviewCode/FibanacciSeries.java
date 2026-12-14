package java_code;

public class FibanacciSeries {

	public static void main(String[] args) {
		int n = 25;
		 
		int a = 0;
		int b = 1;
		
		System.out.println("Fibonacci Series");
		for(int i=1; i<=n; i++) {
			
			System.out.print(a+" ");
			
			int c = a + b;
			a = b;
			b = c;
		}

	}

}
