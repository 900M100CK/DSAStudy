import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Box<E>{
    private E _content;

    //constructors
    public Box(E content){
        this._content = content;
    }

    //helpers
    public E get_content() {
        return _content;
    }
}


public class Main {
    public static void main(String[] args) {
        Box<Integer> b1 = new Box<>(2026);

        ArrayListADT<Integer> test = new ArrayListADT<>();
        test.add(10);
        test.add(20);
        test.add(30);
        test.add(40);
        test.add(50);
        test.add(60);
        test.add(70,1);
        for(int i = 0; i <= 10;i++){
        }
        System.out.println(test);


    }
}