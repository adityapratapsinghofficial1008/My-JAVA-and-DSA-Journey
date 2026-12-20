import java.util.*;
import java.util.Scanner;


public class HollowRhombusPattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of rhombus:");
        int n = sc.nextInt();

        for (int i=1; i<=n; i++ ){

          //To print spaces
          for (int j=n; j>=i; j--){
             System.out.print(" ");
          }

          //To printh stars
          for (int j=1; j<=n; j++){
            if ( i==1 || i==n || j==1 || j==n ){   //i==1 and i==n will print only the first and last line and whereas j==1 and j==n will be the other two opposite edges of the rhobmus
              System.out.print("*");
            }else{
              System.out.print(" ");
            } 
          } 

          System.out.println();
        } 

    }
}

