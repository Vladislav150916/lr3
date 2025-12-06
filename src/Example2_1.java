
import java.util.Scanner;

public class Example2_1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input day of week");
        String dayOfWeek = in.nextLine();

        if (dayOfWeek.contains("onday")){                           //Позволяет воспринимать дни и с большой, и с маленькой начальной буквы
            System.out.println(dayOfWeek + " is 1st day of week");
        } else if (dayOfWeek.contains("uesday")) {
            System.out.println(dayOfWeek + " is 2nd day of week");
        } else if (dayOfWeek.contains("ednesday")) {
            System.out.println(dayOfWeek + " is 3rd day of week");
        } else if (dayOfWeek.contains("hursday")) {
            System.out.println(dayOfWeek + " is 4th day of week");
        } else if (dayOfWeek.contains("riday")) {
            System.out.println(dayOfWeek + " is 5th day of week");
        } else if (dayOfWeek.contains("aturday")) {
            System.out.println(dayOfWeek + " is 6th day of week");
        } else if (dayOfWeek.contains("unday")) {
            System.out.println(dayOfWeek + " is 7th day of week");
        } else {
            System.out.println("Wrong day");
        }
        in.close();
    }
}
