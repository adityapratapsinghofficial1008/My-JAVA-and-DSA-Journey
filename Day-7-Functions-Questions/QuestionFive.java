//Write a Java method to compute the sum of the digits in an integer.

import java.util.*;
import java.util.Scanner;

public class Main {

    public static int sumOfDigitsInAnInteger(int num) {

        int sum = 0;

        while (num > 0) {

            int lastDigit = num % 10;

            sum = sum + lastDigit;

            num = num / 10;
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int num = sc.nextInt();

        int sum = sumOfDigitsInAnInteger(num);

        System.out.println("Sum of digits: " + sum);

        sc.close();
    }
}
