/**
 * BubbleSort
 */

// compares adjacent elements and swap
// each time last largest element get on last index of length-i
public class BubbleSort {

    public static void main(String[] args) {
        

        int[] arr = {9,10,5,2,4,7,3,1};

        int n = arr.length;

        int temp;

        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }

    }
}