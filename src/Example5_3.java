
import java.util.Scanner;

public class Example5_3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input count of numbers");
        int count = in.nextInt();

        int num = 0;
        int result = 0;
        int i = 1;
        do {
            if (num % 5 == 2 || num % 3 == 1) {
                result += num;
                System.out.print(num);
                if (i < count) {
                    System.out.print(" + ");
                } else {
                    System.out.print(" = " + result);
                }
                i++;
            }
            num++;
        }
        while (i <= count);
        in.close();
    }
}
