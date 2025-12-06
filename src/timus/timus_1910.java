package timus;

import java.util.Scanner;

public class timus_1910 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int size = in.nextInt();
        int[] wall = new int[size];

        for (int i =0; i < wall.length; i++){
            wall[i] = in.nextInt();
        }

        int maxPower = 0;
        int index = 0;
        for (int i = 0; i < (wall.length - 2); i++){
            if (maxPower < (wall[i] + wall[i+1] + wall[i+2])){
                maxPower = wall[i] + wall[i+1] + wall[i+2];
                index = i + 2;
            }
        }
        System.out.print(maxPower + " " + index );
        in.close();
    }
}
