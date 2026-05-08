import NonTableSorting.MergeSort;

class main{
    public String repeat1(String s, int n){
        String arr = "";
        for(int i = 0; i < n; i++){
            arr += s;
        }
        return arr;
    }
    public StringBuilder repeat2(String s, int n){
        StringBuilder arr = new StringBuilder();
        for(int i = 0; i < n; i++){
            arr.append(s);
        }
        return arr;
    }

    public String hex(int decimal){
        switch (decimal){
            case 10:
                return "a";
            case 11:
                return "b";
            case 12:
                return "c";
            case 13:
                return "d";
            case 14:
                return "e";
            case 15:
                return "f";
            default:
                String num = Integer.toString(decimal);
                return num;
        }
    }
    public void BinarySearch(int[] arr, int index){

    }
    public void divide(int[] arr,int L, int R, int item){
        int M = (R + L) /2;
        

    }


    void main(){
        int[] arr1 = {5,4,1,2,9,8,7};
//        long startTime = System.nanoTime();
//        repeat2("A", 5000000);
//
//        long endTime = System.nanoTime();
//
//        long elapsedTime = endTime - startTime;

//        System.out.println("Excution time: " + elapsedTime + "ns.");

//        hoarePatrition(arr,0,6);
//        QuickSort test = new QuickSort(arr,0,5);
//        MergeSort sort1  = new MergeSort(arr,0,5);
//        System.out.println(Arrays.toString(arr));

//        int[] arr1 = {5,4,1,2,9,8,7};
//        BubbleSort newarr1 = new BubbleSort(arr1);
//        System.out.println(Arrays.toString(arr1));
//        int[] arr = {5,4,1,2,9,8,7};
//        System.out.println(arr.length -arr.length/2);

//        int decimal = 96354;
//        StringBuilder hex = new StringBuilder();
//        System.out.println();
//        int a = 0;
//
//
//
//        for(int i = 0; decimal > 0;  i++){
//            hex.append(hex(decimal % 16));
//            decimal =  decimal / 16;
//        }
//        System.out.println(hex);
        int[] coin = {10,20,5,1,2,50,30};
        int[] amount = {10,5,6,7,8,9,15};
        int target = 923;
        System.out.println(increaseCapacity(44, 0.75));
//        QuickSort(coin,amount,0,6);
//        System.out.println(Arrays.toString(coin));
//        System.out.println(Arrays.toString(amount));
//        int maxCoint =0;
//        for(int i = arr.length - 1; i >= 0 ; i--){
//            maxCoint  += target / arr[i];
//            int mod = target % arr[i];
//            if(mod > 0){
//                target = mod;
//            }
//        }
//        System.out.println(target);
    }
    public int increaseCapacity(int capacity, double loadFactor){
        double n1 = Math.round(capacity * (1.0+loadFactor));
        int n2 = (int) n1;
        int exponent = 0;
        while(n2 > 0){
            n2 = n2 / 2;
            exponent++;
        }
        return Math.powExact(2,exponent);
    }
    public void QuickSort(int[]arr,int[]arr2, int L, int R){
        recursionOfHoare(arr,arr2, L, R);
    }
    public int hoarePatrition(int[] arr,int[] arr2, int L, int R) {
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
            swap(arr2,i,j);
        }
        int p = j;
        return p;
    }
    public void recursionOfHoare(int[] arr,int[] arr2,int L, int R){
        if(L >= R){
            return;
        }
        int P = hoarePatrition(arr,arr2, L,R);
        recursionOfHoare(arr,arr2,L, P);
        recursionOfHoare(arr, arr2,P+1, R);
    }
    public void swap(int[]arr, int i, int j){
        int temp = arr[j];
        arr[j] = arr[i];
        arr[i] = temp;
    }
}
