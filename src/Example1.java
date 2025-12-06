
import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input number from 1 to 7");
        int number = in.nextInt();

        switch (number){
            case 1:
                System.out.println(number + " is Monday");
                break;
            case 2:
                System.out.println(number + " is Tuesday");
                break;
            case 3:
                System.out.println(number + " is Wednesday");
                break;
            case 4:
                System.out.println(number + " is Thursday");
                break;
            case 5:
                System.out.println(number + " is Friday");
                break;
            case 6:
                System.out.println(number + " is Saturday");
                break;
            case 7:
                System.out.println(number + " is Sunday");
                break;
            default:
                System.out.println(number + " is wrong number");
        }
        in.close();
    }
}
