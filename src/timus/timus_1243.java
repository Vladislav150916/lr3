package timus;

import java.math.BigInteger;
import java.util.Scanner;

public class timus_1243 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        BigInteger count = in.nextBigInteger();
        BigInteger gnomes = new BigInteger("7");
        BigInteger result = count.mod(gnomes);
        System.out.println(result);
        in.close();
    }
}
