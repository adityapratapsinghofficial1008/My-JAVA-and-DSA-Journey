import java.util.*;
import java.util.Scanner;

public class FactorialOfANumber {

    public static int FactOfANumber(int num){

      int factorial = 1;

      if (num == 1 || num == 0){
        factorial = 1;
      } else {
        for (int i=num; i>=1 ;i--){
          factorial = factorial*i;
        } 
      }

      return factorial;
    }

    public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);
      
      System.out.println("Enter the number:");
      int num = sc.nextInt();

      int factorial = FactOfANumber(num);
      System.out.println("Factorial = " + factorial);
    }
}
