import java.util.*;
import java.util.Scanner;

public class MultiplicationOfTwoNumbers {

    public static int MultTwoNums(int a, int b){
      int product = a * b;
      return product;
    }

    public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);
      
      System.out.println("Enter the first number:");
      int a = sc.nextInt();

      System.out.println("Enter the second number:");
      int b = sc.nextInt();

      int product = MultTwoNums(a, b);
      System.out.println("a * b = " + product);
    }
}
