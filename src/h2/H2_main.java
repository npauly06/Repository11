package h2;

public class H2_main {
	public static void main(String[] args) {
		benchmark(40);
		
	}
	
	static long[] cache = new long[1000];
	
	public static long fibonacci(int n) {
		if (n <= 2) return 1;
		return fibonacci(n - 1) + fibonacci(n - 2);
	}
	
	public static long fibonacciCached(int n) {
		if (n <= 2) return 1;
		
		if (cache[n] != 0) {
			return cache[n];
		}
		
		cache[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2);
		return cache[n];
	}
	
	public static long fibonacciIterative(int n) {
		if (n <= 2) return 1;
		
		long a = 1, b = 1, c = 0;
		
		for (int i = 3; i <= n; i++) {
			c = a + b;
			a = b;
			b = c;
		}
		return c;
	}
	
	public static void benchmark(int n) {
		
		long start, end;
		
		start = System.nanoTime();
		long r1 = fibonacci(n);
		end = System.nanoTime(); 
		System.out.println("Result recursive: " + r1);
		System.out.println("Elapsed nanoseconds (fibonacci): " + (end - start));
		
		start = System.nanoTime();
		long r2 = fibonacciCached(n);
		end = System.nanoTime();
		System.out.println("Result cached: " + r2);
		System.out.println("Elapsed nanoseconds (fibonacciCached): " + (end - start));
		
		start = System.nanoTime();
		long r3 = fibonacciIterative(n);
		end = System.nanoTime();
		System.out.println("Result iterative: " + r3);
		System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (end - start));
		
	}
	

}
