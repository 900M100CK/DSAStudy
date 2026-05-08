package NonTableSorting;

public class MergeSort {
    public MergeSort(int[] arr,int L, int R){
        divide(arr, L, R);
    }

    public void divide(int[] arr,int L, int R){
        //Divide: Divide the list or array recursively
        // into two halves until it can no more be divided.
        if(L >= R) {
            return;
        }
        int M  = (L+R)/2;
        divide(arr,L, M);
        divide(arr, M+1,R);
        Merge(arr, L,M,R);
    }

    public void Merge(int  arr[],int L,int M, int R){
        int n1  = M - L + 1;
        int n2 = R - M;
        int []Left = new int[n1];
        int  []Right = new int[n2];

        for(int i = 0;i < n1;i++) {
            Left[i] = arr[L+i];
        }
        for(int i= 0; i < n2;i++) {
            Right[i] = arr[M+1+i];
        }

        //compare
        int i = 0; int j=0;
        int k = L;
        while(i < n1 && j < n2){
            if(Left[i] <= Right[j]){
                arr[k] = Left[i];
                i++;
            }
            else{
                arr[k] = Right[j];
                j++;
            }
            k++;
        }

        // Copy remaining elements of L[] if any
        while (i < n1) {
            arr[k] = Left[i];
            i++;
            k++;
        }

        // Copy remaining elements of R[] if any
        while (j < n2) {
            arr[k] = Right[j];
            j++;
            k++;
        }
    }
}
