package string;
import java.util.Scanner;
import java.util.Scanner;

public class check_ascii {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter an uppercase character:");
        char ch = sc.next().charAt(0);

        if (ch >= 65 && ch <= 90) {
            ch = (char)(ch + 32);
            System.out.println("Lowercase: " + ch);
        }
        else {
            System.out.println("Enter an uppercase character");
        }
    }
}
