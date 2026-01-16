package p1;

public class P1_main {
	public static void main(String[] args) {
		double a = 5.0;
		int b = 6;
		
		double c = 0.0;
		
		c = berechnePotRek(a,b);
		System.out.println(a + " hoch " + b + " ist " + c);
		
		c = berechnePotIt(a,b);
		System.out.println(a + " hoch " + b + " ist " + c);
	}
	
	public static double berechnePotRek(double a, int b) {
		if (b == 0) {
			return 1.0;
		} else {
			return a * berechnePotRek(a,b-1);
		}
	}
	
	public static double berechnePotIt(double a, int b) {
		if (b == 0) return 1.0;
		double c = a;
		for (int i = 1; i < b; ++i) {
			c *= a;
		}
		return a * berechnePotIt(a, b);
	}

}
