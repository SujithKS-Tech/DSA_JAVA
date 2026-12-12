package BasicsandLoops;

import java.util.Scanner;

import java.util.Scanner;

public class Largestof3numbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number 1:");
        int num1 = sc.nextInt();

        System.out.println("Enter number 2:");
        int num2 = sc.nextInt();

        System.out.println("Enter number 3:");
        int num3 = sc.nextInt();

        if (num1 > num2 && num1 > num3) {
            System.out.println("Num1 is largest");
        }
        else if (num2 > num1 && num2 > num3) {
            System.out.println("Num2 is largest");
        }
        else if (num3 > num1 && num3 > num2) {
            System.out.println("Num3 is largest");
        }
        else if (num1 == num2 && num2 == num3) {
            System.out.println("All three numbers are equal");
        }
        else if (num1 == num2) {
            System.out.println("Num1 and Num2 are equal and largest");
        }
        else if (num1 == num3) {
            System.out.println("Num1 and Num3 are equal and largest");
        }
        else if (num2 == num3) {
            System.out.println("Num2 and Num3 are equal and largest");
        }

        sc.close();
    }
}