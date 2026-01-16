package p3;

public class P3_main {
	public static void main(String[] args) {
		int kapital = 1004;
		int n = 2;
		System.out.println("Das verzinste Startkapital von " + kapital + "€ hat nach " + n + " Jahren einen Wert von " + verzinsen(kapital, n) + "€.");
	}
	
	public static int verzinsen(int kapital, int n) {
		if (n == 0) {
			return kapital;
		} else {
			return verzinsen((int)(kapital * 1.05), n- 1);
		}
	}
	
	

}
