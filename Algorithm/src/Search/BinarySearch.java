package Search;

public class BinarySearch {
    public BinarySearch(int[]arr, int target){
        int Left = 0;
        int Right = arr.length-1;
        int median = (Right+Left)/2;
        if(target > median){
            Left= arr[arr.length/2];
            median = arr[((arr.length-1 - arr.length/2)/2)];
        }
    }
}
