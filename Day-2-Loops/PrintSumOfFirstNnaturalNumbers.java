import java.util.*;
import java.util.Scanner;

public class PrintSumOfFirstNnaturalNumbers {
    public static void main (String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int sum = 0;

        System.out.println("Enter the value of N:");
        int N = sc.nextInt();

        if(N<=0){
            System.out.println("Invalid value of N, Please Try Again");
        } else {
            for (int i=1;i<=N;i++){
                sum+=i;
            } 

            System.out.println("Sum is: " + sum);
        }
    }
}
