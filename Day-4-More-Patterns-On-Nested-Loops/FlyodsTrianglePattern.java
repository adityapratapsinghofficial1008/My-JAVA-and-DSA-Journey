import java.util.*;
import java.util.Scanner;

public class FlyodsTrianglePattern {
    public static void main(String[] args) {
      
      Scanner sc = new Scanner(System.in);
      int num = 1;

      System.out.println("Enter the ending number/number of rows: ");

      int n = sc.nextInt();
      
      System.out.println("The Pattern is:");
      for (int i = 1; i <= n ; i++){
        for (int j=1; j<=i ; j++){
          System.out.print(num + " ");
          num++;
        }

        System.out.println();
      } 

    }
}
