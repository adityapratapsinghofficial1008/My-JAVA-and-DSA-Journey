//Question 1 : Write a Java method to compute the average of three numbers.

import java.util.*;
import java.util.Scanner;

public class QuestionOne {

    public static float AvgOfThreeNums(int num1, int num2, int num3){
      int sum = num1 + num2 + num3;
      float avg = sum/3;

      return avg;
    }

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      System.out.println("Enter the 1st number:");
      int num1 = sc.nextInt();

      System.out.println("Enter the 2nd number:");
      int num2 = sc.nextInt();

      System.out.println("Enter the 3rd number:");
      int num3 = sc.nextInt();

      float average = AvgOfThreeNums(num1, num2, num3);
      System.out.println("Average of " + num1 + ", " + num2 + " and " + num3 + " is: " + average);
    }
}
