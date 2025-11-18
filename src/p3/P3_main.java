package p3;

public class P3_main {

	public static void main(String[] args) {

		int[][] matrix = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		int[][] m1 = new int[3][3];
		int[][] m2 = new int[3][3];
		// +1 jedes matrix element
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				m1[i][j] = matrix[i][j] + 1;
			}

		}

		// print matrix
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				System.out.print(m1[i][j]);
			}
			System.out.println();
		}

		// summe aller Elemente
		int summe = 0;
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				summe = summe + matrix[i][j];
			}
		}
		System.out.println(summe);

		// rotation um 90 grad uhrzeigersinn
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				m2[j][matrix.length-i-1] = matrix[i][j];
			}

		}
		for (int i = 0; i < m2.length; i++) {
			for (int j = 0; j < m2[i].length; j++) {
				;
			}

		}
		
		
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				System.out.print(m2[i][j]);
			}
			System.out.println();
		}

	}
}
