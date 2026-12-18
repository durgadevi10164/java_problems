package string;
import java.util.Scanner;
class Stringcount{
    void operation(String str){
        int lower=0;
        int upper=0;
        for (int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if ( ch>=65 && ch<=90){
                upper++;
            }
            else if(ch>=97 && ch<=122){
                lower++;
            }
        }
        System.out.println("lower:"+lower);
        System.out.println("Upeer:"+upper);
    }
}

public class lowercase_uppercase {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a word");
        String word =sc.nextLine();
        Stringcount obj=new Stringcount();
        obj.operation(word);
    }
}
