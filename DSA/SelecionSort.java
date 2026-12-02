
// in each iteration we find the min or larget value and move to first or last index
// and we keep comparing by increasing i value so first should be next

public class SelecionSort {
    public static void main(String[] args) {
        
        int[] arr = {9,10,5,2,4,7,3,1};

        int n = arr.length;

        for(int i=0;i<n-1;i++){
            int min_index = i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min_index]){
                    min_index=j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
        }

        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }
    }
}
