
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class Example10 {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner in = new Scanner(System.in);

        System.out.println("Input array`s size: ");
        int size = in.nextInt();
        Integer [] array = new Integer[size];

        System.out.print("Array: ");
        for (int i = 0; i < array.length; i++){
            array[i] = random.nextInt(10);
            System.out.print(array[i]);
            if (i < (array.length - 1)){
                System.out.print(", ");
            } else {
                System.out.println();
            }
        }

        Arrays.sort(array, Collections.reverseOrder());
        System.out.print("Array after sort: ");
        for (int i = 0; i < array.length; i++){
            System.out.print(array[i]);
            if (i < (array.length - 1)){
                System.out.print(", ");
            } else {
                System.out.println();
            }
        }
        in.close();
    }
}
