
import java.util.Scanner;

public class Example3_3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input count of numbers");
        int count = in.nextInt();
        if (count < 1){
            System.out.println("Wrong count");
            return;
        }

        int[] array = new int[count];

        int i = 0;
        do {
            if (i == 0 || i == 1){
                array[i] = 1;
            } else {
                array[i] = array[i-1] + array[i-2];
            }
            System.out.print(array[i]);

            if (i < (array.length - 1)){
                System.out.print(", ");
            }
            i++;
        }
        while (i < array.length);
        in.close();
    }
}
