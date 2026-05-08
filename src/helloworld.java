import java.util.Scanner;

public class helloworld {
    public static void main(String[] args) {

        int year = 2026;
        String name = "khang";
        Scanner sc = new Scanner(System.in);


        System.out.println("What your name");
        String yourName = sc.nextLine();

        System.out.println("What your age");
        int age = Integer.parseInt(sc.nextLine());

        System.out.println("hello " + yourName);
        System.out.println("hello " + age);

        System.out.println("hello " + year);
        System.out.println("hello " + name);
        System.out.println("Hello world");

        int day = 4;
        switch (day) {
            case 5:
                System.out.println("Today is Friday");
            case 6:
                System.out.println("Today is Saturday");
                break;
            case 7:
                System.out.println("Today is Sunday");
                break;
            default:
                System.out.println("Looking forward to the Weekend");
        }
    }
}
