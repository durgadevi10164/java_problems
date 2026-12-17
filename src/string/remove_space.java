package string;
import java.util.Scanner;

public class remove_space {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        String n_word="";
        for (int i=0;i<word.length();i++) {
            char ch = word.charAt(i);
            if (ch != ' ') {
                n_word = n_word + ch;
            }
        }
        System.out.println(n_word);
    }
}
