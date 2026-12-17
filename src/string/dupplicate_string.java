package string;

import java.util.Scanner;

public class dupplicate_string {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String word = sc.nextLine();
        String n_word = "";

        for (int i = 0; i < word.length(); i++) {

            boolean counted = false;

            for (int j = 0; j < i; j++) {

                if (word.charAt(i) == word.charAt(j)) {
                    counted = true;
                    break;
                }
            }

            if (counted) {
                continue;
            }

            n_word = n_word + word.charAt(i);
        }

        System.out.println(n_word);
    }
}
