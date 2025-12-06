
import java.util.Scanner;

public class Example2_2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Input day of week");
        String dayOfWeek = in.nextLine();

        switch (dayOfWeek){
            case "Monday" :
            case "monday" :
                System.out.println(dayOfWeek + " is 1st day of week");
                break;
            case "Tuesday" :
            case "tuesday" :
                System.out.println(dayOfWeek + " is 2nd day of week");
                break;
            case "Wednesday" :
            case "wednesday" :
                System.out.println(dayOfWeek + " is 3rd day of week");
                break;
            case "Thursday" :
            case "thursday" :
                System.out.println(dayOfWeek + " is 4th day of week");
                break;
            case "Friday" :
            case "friday" :
                System.out.println(dayOfWeek + " is 5th day of week");
                break;
            case "Saturday" :
            case "saturday" :
                System.out.println(dayOfWeek + " is 6th day of week");
                break;
            case "Sunday" :
            case "sunday" :
                System.out.println(dayOfWeek + " is 7th day of week");
                break;
            default:
                System.out.println("Wrong day");
        }
        in.close();
    }
}