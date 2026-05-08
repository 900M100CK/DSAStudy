package Hashing;

public class PolynomialRollingHash {
    private String s;
    private final int p = 31;

    public PolynomialRollingHash(String s){
        this.s = s;
    }

    public int hash(){
        int hash = 0;
        for(char c : s.toCharArray()){
            hash = hash*p + c;
        }
        return hash;
    }

}
