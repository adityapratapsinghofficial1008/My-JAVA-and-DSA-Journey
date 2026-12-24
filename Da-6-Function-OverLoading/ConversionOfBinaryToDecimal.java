import java.util.*;
import java.util.Scanner;

public class ConversionOfBinaryToDecimal {

  public static void BinToDec(int n){

    int binNum = n;
    int pow=0;
    int decValue=0;

    while(n > 0){
      int lastDigit = n%10;
      decValue = decValue + (lastDigit * (int)Math.pow(2, pow));

      pow++;
      n = n/10;
    }

    System.out.println("Decimal of " +binNum+ " is: " + decValue);
  }

  public static void main(String[] args){

    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter the binary number:");
    int num = sc.nextInt();

    BinToDec(num);

  }
}
