//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class main {
    public void longestCommonPrefix(String[] strs) {
        for(int i= 0; i<= strs.length; i++){
            String s = strs[i].substring(0,i++);
            System.out.println(s);
        }
    }

    void main() {
        String[] strs = {"flower","flow","flight"};
        longestCommonPrefix(strs);
    }
}
