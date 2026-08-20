import java.util.Scanner;

public class stringPallindrom {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter String: ");
        String s1 = input.nextLine();
        pallindrome(s1);
        if(pallindrome(s1)){
            System.out.println("String is Pallindrome");
        } else {
            System.out.println("String is not Pallindrome");
        }

    }

    public static boolean pallindrome(String s1) {
        String s2 = "";
        String s4 = s1.
        for (int i = s1.length() - 1 ; i >= 0; i--) {
            s2 = s2 + s1.charAt(i);
        }
        return s1.equals(s2);
    }
}
