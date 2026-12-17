package string;
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        String original=word;
        String rev="";
        for(int i=word.length()-1;i>=0;i--){
            rev=rev+word.charAt(i);
        }
        System.out.println(rev);
        if(original.equals(rev)){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }


}
