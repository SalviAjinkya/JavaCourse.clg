import java.util.Scanner;

public class stringReverse {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter string: ");
        String s1 = input.nextLine();

        rev(s1);
        System.out.println("Reversed string is: " + rev(s1));

        numVowel(s1);
        System.out.println("Number of vowels in given string is: "+ numVowel(s1));
    }

    public static String rev(String s1) {
        String s2 = "";
        for (int i = s1.length() - 1; i >= 0; i--) {
            s2 = s2 + s1.charAt(i);
        }
        return s2;
    }

    public static int numVowel(String s1) {
        int countVowel = 0;
        String lowerS1 = s1.toLowerCase();
        for(int i = 0; i < lowerS1.length(); i++){
            char ch = lowerS1.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                countVowel++;
            }
        }
        return countVowel;
    }
}
