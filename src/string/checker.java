package string;

import java.util.Scanner;

class String_dsa {

    void operation_dsa(String word) {

        int digit = 0;
        int alpha = 0;
        int spl_char = 0;

        for (int i = 0; i < word.length(); i++) {

            char ch = word.charAt(i);

            if ((ch >= 65 && ch <= 90) || (ch >= 97 && ch <= 122)) {
                alpha++;
            }
            else if (ch >= 48 && ch <= 57) {
                digit++;
            }
            else {
                spl_char++;
            }
        }

        System.out.println("Digit: " + digit);
        System.out.println("Alphabets: " + alpha);
        System.out.println("Special characters: " + spl_char);
    }
}

public class checker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String word = sc.nextLine();

        String_dsa obj = new String_dsa();

        obj.operation_dsa(word);
    }
}

