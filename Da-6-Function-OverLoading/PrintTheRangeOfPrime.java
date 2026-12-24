import java.util.*;
import java.util.Scanner;

public class PrintTheRangeOfPrime {

  public static boolean IsPrimeOrNot(int n){
      
    //for n>=2
    for (int i=2; i<=Math.sqrt(n) ; i++ ){
      if (n%i == 0){
        return false;
      } 
    } 

    return true;
  }

  public static void PrintPrimeRange(int n){
    for (int i=2; i<=n ; i++ ){
      if (IsPrimeOrNot(i)){
        System.out.print(i+" -> ");
      } 
    }
    System.out.println(); 
  }

  public static void main(String[] args){

    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter the range:");
    int num = sc.nextInt();
    
    PrintPrimeRange(num);
    
  }
}
