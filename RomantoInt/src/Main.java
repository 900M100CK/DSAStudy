
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Main {
    public int valueOf(char c){
        switch (c){
            case 'I' :
                return 1;
            case 'V' :
                return 5;
            case 'X' :
                return 10;
            case 'L' :
                return 50;
            case 'C':
                return 100;
            case 'D' :
                return 500;
            case 'M' :
                return 1000;
        }
        return 0;
    }
    void main() {
        String s = "III";
        int nums = 0;
        int[] map = new int[128];
        map[(int)'I'] = 1;
        map[(int)'V'] = 5;
        map[(int)'X'] = 10;
        map[(int)'L'] = 50;
        map[(int)'C'] = 100;
        map[(int)'D'] = 500;
        map[(int)'M'] = 1000;
        for(int i = 0; i < s.length()-1;i++){
            int curr = map[(int)s.charAt(i)];
            int next = map[(int)s.charAt(i+1)];
            if(curr < next){
                nums -= curr;
            }
            else{
                nums += curr;
            }
        }
        nums += map[(int)s.charAt(s.length()-1)];


//        char[] trans = s.toCharArray();
//        for(int i = 0; i < s.length()-1;i++){
//            if(valueOf(trans[i]) < valueOf(trans[i+1])){
//                nums += -valueOf(trans[i]);
//            }
//            else {
//                nums += valueOf(trans[i]);
//            }
//        }
//        nums += valueOf(trans[s.length()-1]);
        System.out.println(nums);
    }
}
