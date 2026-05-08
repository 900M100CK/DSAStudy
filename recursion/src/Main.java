//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

class main {
    void main() {
        int[][] maze = {
                {0,0,0},
                {0,0,0},
                {0,0,0}
        };
        findPath(0,0," ");
    }
    public void findPath(int x, int y, String path){
        if(x == 2 && y ==2){
            System.out.println(path);
            return;
        }
        if(y<3) findPath(x,y+1,path + "D");
        if(x<3) findPath(x+1, y, path + "R");


    }


    public static void countDown(int n) {
        System.out.println(n);
        if (n == 0) {
            return;
        }
        countDown(n - 1);
    }

    public static void countUp(int n) {
        if (n == 0) {
            return;
        }

        countUp(n - 1);
        System.out.println(n);
        if (n == 6) System.out.println("happy");
    }

    public int SumOfDigit(int n) {
        if (n >0) {
            return n % 10 + SumOfDigit(n / 10);
        }
        return n;
    }
}