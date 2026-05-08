import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//    int x = 1234;
//    char temp =' ';
//    String Number = Integer.toString(x);
//    char[] chainOfNumber = Number.toCharArray();
//    for(int i = 0; i < Number.length()-1;i++){
//        for(int y = i+1; y < Number.length();y++){
//            temp  = chainOfNumber[i];
//            chainOfNumber[i] = chainOfNumber[y];
//            chainOfNumber[y]= temp;
//        }
//    }
//    String Number_reverse =new String(chainOfNumber);
//    int x_reverse = Integer.parseInt(Number_reverse);
//    System.out.print(x_reverse);
//    O(n^2)
        int x = 1230;
        if (x < 0 || x %10 == 0) System.out.println(0);
        else if (x == 0) System.out.println(1);
        int original = x;
        int x_reverse = 0;
        while (x > 0) {
            x_reverse = x % 10 + x_reverse * 10;
            x = x / 10;
            if (x_reverse == 0) break;
            else if (x == x_reverse) System.out.println(1);
            ;
        }
        if (original == x_reverse) System.out.println(1);
        else {
            System.out.println(0);
        }
    }
}
