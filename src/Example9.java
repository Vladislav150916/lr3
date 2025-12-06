
import java.util.Random;
import java.util.Scanner;

public class Example9 {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner in = new Scanner(System.in);

        System.out.println("Input array`s size: ");
        int size = in.nextInt();
        int[] array = new int[size];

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

        int minValue = array[0];
        for (int i = 0; i < array.length; i++){
            if (minValue > array[i]){
                minValue = array[i];
            }
        }

        System.out.print("Min value: " + minValue + ", index in array: ");

        for (int i = 0; i < array.length; i++){
            if (array[i] == minValue){
                System.out.print("["+i+"] ");
            }
        }
        in.close();
    }
}
