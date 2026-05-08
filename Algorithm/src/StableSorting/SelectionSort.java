package StableSorting;

public class SelectionSort {
    public SelectionSort(int[] arr){
        int temp =0;
        for(int i = 0; i < arr.length;i++){
            int index = i;
            for(int y = i+1; y < arr.length; y++){
                if(arr[index] > arr[y]){
                    index = y;
                }
            }
            temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp ;
        }
    }
}
