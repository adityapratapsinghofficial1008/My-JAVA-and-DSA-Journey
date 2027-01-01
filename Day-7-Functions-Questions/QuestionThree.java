//Question 3 : Write a Java program to check if a number is a palindrome in Java? ( 121 is a palindrome, 321 is not) 

import java.util.*;
import java.util.Scanner;

public class QuestionThree {

    public static void isPalindrome (int num){
        int originalNum = num;
        int reverse = 0;

        while (num > 0) {

            int digit = num % 10;

            reverse = reverse * 10 + digit;

            num = num / 10;
        }

        if (originalNum == reverse) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }


    }

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      System.out.println("Enter the number:");
      int num = sc.nextInt();
      
      isPalindrome(num);
    }
}
