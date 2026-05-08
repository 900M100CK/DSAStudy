import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int count = 0;
        String s = "pwwkew";
        int R = 0;
        int L = 1;
        String n = "";
        int length = s.length();
        while(L != length){
            n= s.substring(R,L);
            for(int i =0; i < n.length()-1; i++)
            {
                for(int y =i+1; y < n.length(); y++)
                {
                    if(n.charAt(i) != n.charAt(y))
                    {
                        L += 1;
                        break;
                    } else{
                        R = y;
                        L = y+1;
                        break;
                    }
                }
            }
        }
        System.out.println(n);


//        ArrayList<Character> storeSubstring = new ArrayList<>();
//        ArrayList<Character> store1 = new ArrayList<>();
//        Character[] substring = new Character[length];
//        for (char ch : s.toCharArray()) {
//            substring[e] = ch;
//            e++;
//        }
//        for(int i = 0; i < length-1; i++){
//            for(int y= i+1; y < length; y++){
//                if(substring[i] != substring[y] && i == (y-1)){
//                    storeSubstring.add(substring[i]);
//                }
//                else if(substring[i] == substring[y]){
//                    store1 = storeSubstring;
//                    storeSubstring.clear();
//                }
//            }





//        for(int i= 0; i < storeSubstring.size()-1; i++){
//            int duplicate = 0;
//            for(int y= i+1; y < storeSubstring.size(); y++){
//                if(storeSubstring.get(i).equals(storeSubstring.get(y))){
//                    duplicate += 1;
//                    System.out.println("the character duplicate is " + storeSubstring.get(y) + ", its index is " + y );
//                    storeSubstring.remove(y);
//                }
//            }
//            System.out.print(storeSubstring.get(i) + " have " );
//            System.out.println(duplicate + " duplicate");
//        }
//        System.out.println(storeSubstring);
//        System.out.println(store1);

    }
}
