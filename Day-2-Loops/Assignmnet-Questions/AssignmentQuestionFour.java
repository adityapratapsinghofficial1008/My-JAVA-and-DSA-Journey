import java.util.*;
import java.util.Scanner; 

public class AssignmentQuestionFour { 
  public static void main(String[] args) { 
    Scanner sc = new Scanner(System.in); 
    int num; // To hold number 

    System.out.println("Entre the Number: ");
    num = sc.nextInt();
    
    for (int i=1; i<=10 ;i++ ){
      System.out.println(num + " x " + i + " = " + num*i);
    } 

  } 
}
