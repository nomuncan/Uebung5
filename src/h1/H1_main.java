package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] myArray = { 1, 2, 3, 4, 5, 6 };
		int[] ArrayCopy = new int[myArray.length];

		for (int i = 0; i < myArray.length; i++) {
			ArrayCopy[i] = myArray[i];
		}

		for (int i = 0; i < myArray.length; i++) {
			myArray[i] = ArrayCopy[myArray.length - i - 1];
			System.out.print(myArray[i]);
		}
	}

}
