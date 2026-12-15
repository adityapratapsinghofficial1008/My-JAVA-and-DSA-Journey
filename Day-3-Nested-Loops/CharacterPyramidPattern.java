import java.util.*;
import java.util.Scanner;

public class CharacterPyramidPattern {
    public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      char ch ='A';

      System.out.println("Enter the number of lines for STAR Pattern: ");
        
      int n = sc.nextInt();
        
      System.out.println();
      System.out.println("Pattern is:");

      for (int i=1; i<=n ;i++ ){
        for (int chars=1; chars <= i; chars++){
            
          System.out.print(ch);
          ch++;  
        }
          
        System.out.println();
      } 
    }
}
