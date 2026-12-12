package BasicsandLoops;

import java.util.Scanner;

public class Sumofdigits {

    public static void main(String[] args) {

        int sum = 0;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        while (num != 0) {

            int digit = num % 10;
            num = num / 10;
            sum = sum + digit;
           

        }

        System.out.println(sum);
    }
}