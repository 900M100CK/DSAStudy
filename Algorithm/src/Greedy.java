import NonTableSorting.QuickSort;

import java.util.Arrays;

public class Greedy {
    public void greedy(){
        int[] arr = {10,20,5,1,2,50};
        int target = 923;
        QuickSort n1 = new QuickSort(arr,0,5);
        System.out.println(Arrays.toString(arr));
        int nums =0;
        for(int i = arr.length - 1; i > 0 ; i--){
            nums  += target / arr[i];
            int mod = target % arr[i];
            if(mod > 0){
                target = mod;
            }
            else {
                break;
            }
        }
    }
}
