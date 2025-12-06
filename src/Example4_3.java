
import java.util.Scanner;

public class Example4_3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input two numbers");
        int a = in.nextInt();
        int b = in.nextInt();

        int startNum;
        int finishNum;
        if (a >= b){
            startNum = b;
            finishNum = a;
        } else {
            startNum = a;
            finishNum = b;
        }

        int length = finishNum - startNum + 1;
        int[] array = new int[length];
        array[0] = startNum;
        System.out.print(array[0]);

        int i = 1;
        do {
            if (array.length > 1) {                 //Чтобы не падало в ошибку при длине массива 1
                array[i] = array[i - 1] + 1;
                System.out.print(", " + array[i]);
                i++;
            }
        }
        while (i < array.length);
        in.close();
    }
}
