import java.util.Scanner;

public class StringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a String: ");
        String str = sc.nextLine();
        System.out.println("The string after changing the case is " + str.toUpperCase());

        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        System.out.println("The string after reversing (manual): " + reversed);

        String reversedBuiltIn = new StringBuilder(str).reverse().toString();
        System.out.println("The string after reversing (built-in): " + reversedBuiltIn);

        System.out.print("\nEnter the second string for comparison: ");
        String str2 = sc.nextLine();
        int diff = str.compareTo(str2);
        System.out.println("The difference between ASCII value is " + diff);

        System.out.print("\nEnter the string to be inserted into first string: ");
        String insertStr = sc.nextLine();
        String combined = str + " " + insertStr;
        System.out.println("The string after insertion is: " + combined);

        System.out.println("\nUppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());

        System.out.print("\nEnter a character: ");
        char ch = sc.next().charAt(0);
        int pos = str.indexOf(ch);
        if (pos >= 0) {
            System.out.println("Position of entered character: " + pos);
        } else {
            System.out.println("Entered character is not present");
        }

        if (str.equalsIgnoreCase(reversedBuiltIn)) {
            System.out.println("Entered string is palindrome");
        } else {
            System.out.println("Entered string is not a palindrome");
        }

        sc.nextLine();
        System.out.print("\nEnter a sentence: ");
        String sentence = sc.nextLine();

        char[] chars = sentence.toCharArray();
        int wordCount = 0, vowels = 0, consonants = 0;
        boolean inWord = false;

        for (char c : chars) {
            if (Character.isLetter(c)) {
                if ("aeiouAEIOU".indexOf(c) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }
                if (!inWord) {
                    wordCount++;
                    inWord = true;
                }
            } else if (Character.isWhitespace(c)) {
                inWord = false;
            }
        }

        System.out.println("No. of words: " + wordCount);
        System.out.println("No. of vowels: " + vowels);
        System.out.println("No. of consonants: " + consonants);

        sc.close();
    }
}
