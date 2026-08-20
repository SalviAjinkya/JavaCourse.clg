import javax.xml.transform.Source;
import java.util.Scanner;

class sidePyramid {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("enter number of rows");
        int rows = input.nextInt();

        int i = 0;
        while (i != rows) {
            int count = 0;
            while (i >= count) {
                System.out.print("* ");
                count++;
            }
            System.out.println();
            i++;
        }
    }


}
