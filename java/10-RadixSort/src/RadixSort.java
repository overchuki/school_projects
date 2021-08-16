import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class RadixSort {

	private static final int arrSize = 25;
	private static final int[] range = {1000,9999};
	private static final int numLength = 4;
	
	private static int[] arr = new int[arrSize];
	private static Random rand = new Random();
	private static ArrayList<Queue<Integer>> qArr = new ArrayList<>();
	
	public static void main(String[] args) {
		System.out.println("Unsorted Random Array:");
		for(int i = 0;i<arrSize;i++) {
			arr[i] = rand.nextInt(range[1]-range[0])+range[0];
			System.out.print(arr[i]+" ");
		}
		
		for(int i = 0;i<10;i++) {
			Queue<Integer> q = new LinkedList<>();
			qArr.add(q);
		}

		for(int i = 0;i<numLength;i++) {
			for(int x = 0;x<arr.length;x++) {
				int cur = arr[x];
				int curNum = (int)(cur%Math.pow(10, i+1))/((int)Math.pow(10, i));
				qArr.get(curNum).add(cur);
			}
			
			int index = 0;
			for(int x = 0;x<qArr.size();x++) {
				int qSize = qArr.get(x).size();
				for(int y = 0;y<qSize;y++) {
					arr[index] = qArr.get(x).remove();
					index++;
				}
			}
		}
		
		System.out.println("\n\nSorted Array:");
		for(int i = 0;i<arrSize;i++) {
			System.out.print(arr[i]+" ");
		}
	}
}
