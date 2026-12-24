import java.util.*;
import java.util.Scanner;

public class NumberIsPrimeOrNot {

  public static boolean IsPrimeOrNot(int n){
      
    //for n>=2
    for (int i=2; i<=n-1 ; i++ ){
      if (n%i == 0){
        return false;
      } 
    } 

    return true;
  }

  public static void main(String[] args){

    Scanner sc = new Scanner(System.in);
    
    System.out.println("Enter the number:");
    int num = sc.nextInt();
    
    System.out.println(IsPrimeOrNot(num));
    
  }
}
