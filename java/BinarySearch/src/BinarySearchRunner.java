import java.util.Arrays;

public class BinarySearchRunner {

    public static int[] arr = new int[42];

    public static void main(String[] args){

        for(int i = 1;i<=42;i++){
            arr[i-1]=i;
        }

        System.out.println(Arrays.toString(arr));

        System.out.println("\nIndex: "+findNumIndexOf(42));
    }

    public static int findNumIndexOf(int goal){
        int minVal=0;
        int maxVal=arr.length;

        while(minVal<maxVal-1){
            int mid=minVal+((maxVal-minVal)/2);
            if(arr[mid]==goal){
                return mid;
            }else if(goal>arr[mid]){
                minVal=mid;
            }else if(goal<arr[mid]){
                maxVal=mid;
            }
        }
        return -1;
    }
}