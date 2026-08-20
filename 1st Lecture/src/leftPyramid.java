import java.awt.*;
import java.util.Scanner;

class leftPyramid {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of rows you want:");
        int rows = input.nextInt();

        int i = 1;
        int star = 1;
        int space = 0;
        while (i <= rows) {
            space = (rows - i - 1);
            while (space > 0) {
                System.out.print(" ");
                space--;
            }
            int starCount = star;
            while (starCount > 0) {
                System.out.print("*");
                starCount--;
            }
            System.out.println();
            star++;
            i++;
        }
    }
}

