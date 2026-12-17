package string;
import java.util.Scanner;

public class vowels_consonent {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        int count_vowels=0;
        int count_consonent=0;
        for(int i=0;i<=word.length()-1;i++){
            char ch=Character.toLowerCase(word.charAt(i));
            if(ch>='a' && ch<='z'){
                if(ch=='a'|| ch=='e'|| ch=='i'||ch=='o'||ch=='u'){
                    count_vowels++;
                }
                else{
                    count_consonent++;
                }
            }
        }
        System.out.println(count_consonent);
        System.out.println(count_vowels);
    }
}
