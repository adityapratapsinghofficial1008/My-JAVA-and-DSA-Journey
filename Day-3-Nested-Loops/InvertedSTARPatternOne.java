import java.util.*;
import java.util.Scanner;

public class InvertedSTARPatternOne {
    public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      System.out.println("Enter the number of lines for STAR Pattern: ");
      int n = sc.nextInt();
      System.out.println();
      System.out.println("Pattern is:");

      for (int i=1; i<=n ;i++ ){
        for (int j=n; j >= i; j--){
          System.out.print("*");
        }
        System.out.println();
      } 
    }
}
