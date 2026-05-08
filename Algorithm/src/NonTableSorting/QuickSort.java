package NonTableSorting;

public class QuickSort {
    public QuickSort(int[]arr, int L, int R){
        recursionOfHoare(arr, L, R);
    }

    public void lomutoPatrition(int[] arr){
        //Consider the last element as the pivot
        int L = 0;
        int R = arr.length-1;
        int pivot = arr[R];
        int j = L-1;
        for(int i = 0; i < R; i++){
            if(arr[i] < pivot){
                j++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        int temp = arr[j+1];
        arr[j+1] = pivot;
        arr[R] = temp;
    }

    public int hoarePatrition(int[] arr,int L, int R) {
        //Consider the first element as the pivot
        int pivot = arr[L + (R - L) / 2];
        int j = R + 1;
        int i = L - 1;


        while (true) {

            do {
                i++;
            }
            while (arr[i] < pivot);

            do {
                j--;
            }
            while (arr[j] > pivot);

            if (i >= j) {
                break;
            }

            swap(arr,i,j);
        }
        int p = j;
        return p;
    }
    public void recursionOfHoare(int[] arr,int L, int R){
        if(L >= R){
            return;
        }
        int P = hoarePatrition(arr, L,R);
        recursionOfHoare(arr,L, P);
        recursionOfHoare(arr, P+1, R);
    }
    public void swap(int[]arr, int i, int j){
        int temp = arr[j];
        arr[j] = arr[i];
        arr[i] = temp;
    }
}
