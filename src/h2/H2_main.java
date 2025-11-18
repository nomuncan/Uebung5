package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 1234;
		int digits = 5;
		int a[] = new int[9];

		digits = (int) Math.log10(n) + 1;
		int b[] = new int[digits];
		for (int i = 0; i < b.length; i++) {
			b[i] = (int) (n / Math.pow(10, digits - i - 1) % 10);
		}
		for (int i = a.length - digits; i < a.length; i++) {
			a[i] = b[i - (a.length - digits)];

		}


	}

}
