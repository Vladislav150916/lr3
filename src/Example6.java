
import java.util.Scanner;

public class Example6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input length");
        int length = 0;
        while (length <= 0) {
            if (in.hasNextInt()) {
                length = in.nextInt();
                if (length <= 0) {
                    System.out.println("Wrong input, try again");
                }
            } else {
                System.out.println("Wrong input, try again");
                in.nextLine();                    //поглощает введенное некорректное значение во избежание зацикливания
            }
        }

        int[] result = new int[length];
        int num = 0;
        System.out.print("Result: ");
        for (int i = 0; i < result.length; num++){
            if (num % 5 == 2){
                result[i] = num;
                System.out.print(result[i]);
                if (i < (result.length - 1)){
                    System.out.print(", ");
                }
                i++;
            }
        }
        in.close();
    }
}
