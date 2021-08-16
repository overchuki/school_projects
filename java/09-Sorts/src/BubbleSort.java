import java.util.Random;

public class BubbleSort {

	private static final int arrSize = 25;
	private static final int[] range = {0,100};
	
	private static int[] arr = new int[arrSize];
	private static Random rand = new Random();
	
	public static void main(String[] args) {
		System.out.println("Unsorted Random Array:");
		for(int i = 0;i<arrSize;i++) {
			arr[i] = rand.nextInt(range[1]-range[0])+range[0];
			System.out.print(arr[i]+" ");
		}
		
		boolean done = false;
		int curRange = arrSize-1;
		while(!done) {
			done = true;
			for(int i = 0;i<curRange;i++) {
				int x = arr[i];
				int y = arr[i+1];
				if(x>y) {
					done = false;
					arr[i] = y;
					arr[i+1] = x;
				}
			}
			curRange--;
		}
		System.out.println("\n\nSorted Array:");
		for(int i = 0;i<arrSize;i++) {
			System.out.print(arr[i]+" ");
		}
	}
}