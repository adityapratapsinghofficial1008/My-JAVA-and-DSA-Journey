import java.util.*;
import java.util.Scanner;

public class ConversionOfDecimalToBinary{

    public static void DecimalToBinary(int n){
        int decNum = n;
        int pow = 0;
        int binVal = 0;

        while(decNum > 0){
            int rem = decNum % 2;
            binVal = binVal + (rem * (int)Math.pow(10, pow));
            pow++;
            decNum = decNum/2;
        }

        System.out.println("The binary value of " + n + " is: " + binVal);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the number:");
        int num = sc.nextInt();
        
        DecimalToBinary(num);
    }
}
