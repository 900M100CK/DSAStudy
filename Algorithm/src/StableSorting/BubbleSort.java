package StableSorting;

public class BubbleSort {
    public BubbleSort(int[] arr){
        int temp = 0;
        for(int i = 0; i < arr.length-1; i++){
            for(int y = i+1; y < arr.length; y++){
                if(arr[y] < arr[i]){
                    temp = arr[i];
                    arr[i] = arr[y];
                    arr[y] = temp;
                }
            }
        }
    }
}
