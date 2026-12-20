import java.util.*;
import java.util.Scanner;


public class DiamondPattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the half-length of diamond:");
        int n = sc.nextInt();

        //Upper half
        for (int i=1; i<=n; i++ ){

          //To print spaces
          for (int j=n; j>=i; j--){
             System.out.print(" ");
          }

          //To print stars
          for (int j=1; j<=i ;j++ ){
            System.out.print(" *");
          }

          System.out.println();

        } 

        //Lower half
        for (int i=1; i<=n; i++ ){

          //To print spaces
          for (int j=1; j<=i; j++){
             System.out.print(" ");
          }

          //To print stars
          for (int j=n; j>=i ;j-- ){
            System.out.print(" *");
          }

          System.out.println();

        }

    }
}

