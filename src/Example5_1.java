
import java.util.Scanner;

public class Example5_1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input count of numbers");
        int count = in.nextInt();

        int num = 0;
        int result = 0;
        for (int i = 1; i <= count; num++){
            if (num % 5 == 2 || num % 3 == 1) {
                result += num;
                System.out.print(num);
                if (i < count){
                    System.out.print(" + ");
                } else {
                    System.out.print(" = " + result);
                }
                i++;
            }
        }
        in.close();
    }
}
