import java.util.*;
import java.util.Scanner;

public class PrintReverseOfANumber {
    public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      System.out.println("Enter the number:");
      int num = sc.nextInt();

      System.out.print("Reversed String is: ");
      
      while(num > 0){
        int lastDigit = num%10;
        System.out.print(lastDigit);
        num/=10;
      }
      System.out.println();
    }
}
