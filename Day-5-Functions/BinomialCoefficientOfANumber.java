import java.util.*;
import java.util.Scanner;

public class BinomialCoefficientOfANumber {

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

    public static float BinomilaCoefficient(int n, int r){
      int nFactorial = FactOfANumber(n);
      int rFactorial = FactOfANumber(r);

      int z = n-r;
      int zFactorial = FactOfANumber(z);

      float result = (nFactorial)/(rFactorial*(zFactorial));
      return result;
    }

    public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);
      
      System.out.println("Enter the number 'n':");
      int n = sc.nextInt();

      System.out.println("Enter the number 'r':");
      int r = sc.nextInt();

      float finalResult = BinomilaCoefficient(n, r);
      System.out.println(n + "C" + r + "=" + finalResult);

    }
}
