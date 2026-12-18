import java.util.*;
import java.util.Scanner;

public class HollowRectanglePattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows;//no. of lines
        int cols; //no. of columns

        System.out.println("Enter the number of rows: ");
        rows = sc.nextInt();

        System.out.println("Enter the number of columns: ");
        cols = sc.nextInt();

        for (int i = 1; i <= rows; i++) {

            for (int j = 1; j <= cols; j++) {

                if (i == 1 || i == rows || j == 1 || j == cols) { // i==1 is first line, i == rows is last line, j==1 is the boundary and j==cols is also another boundary -> We want "*" to be printed at these positions only
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }
}
