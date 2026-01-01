package my.Practice;

import java.util.Scanner;

public class PrimeChunks {
    static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine(); // take number as string

        int len = input.length();

        // check substrings of different lengths
        for (int size = 1; size <= len; size++) {
            System.out.println("Checking " + size + "-digit numbers:");
            for (int i = 0; i <= len - size; i++) {
                String sub = input.substring(i, i + size);
                int val = Integer.parseInt(sub);
                if (isPrime(val)) {
                    System.out.println(val);
                }
            }
        }
    }
}
