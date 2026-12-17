package string;
import java.util.Scanner;

public class count_word {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        int count=0;
        for(int i=0;i<word.length();i++){

            char ch=word.charAt(i);
            if (word.charAt(i) != ' ' &&
                    (i == 0 || word.charAt(i - 1) == ' ')) {

                count++;
            }

        }
        System.out.println(count);
    }
}
