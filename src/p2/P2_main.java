package p2;

public class P2_main {

	public static void main(String[] args) {
		int [] numbers = {6,2,-10,6,5};
		int max = 3;
		int minIndex= 2;
		
		
		max = numbers[0];
		minIndex= 0;
		for(int i = 0; i<numbers.length; i++) {
				if(numbers[i]>max) {
					max = numbers[i];
					minIndex= i;
				}
			}
			
				System.out.println(max);
				System.out.println(minIndex);
		}
		
		
	
		
		
		
		
	}

