package string;
import java.util.Scanner;


class String_operations{
    void reverse(String str){
        String rev="";
        String n_word="";
        String r_word="";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch!=' '){
                rev=rev+ch;
            }
            else{
                n_word=rev;
                for(int j= n_word.length()-1;j>=0;j--){
                    char ch1=n_word.charAt(j);
                    r_word=r_word+ch1;
                }
                r_word=r_word+" ";
                rev="";
            }


        }
        for (int j = rev.length() - 1; j >= 0; j--) {
            r_word = r_word + rev.charAt(j);
        }
        System.out.println(r_word);
    }

}

public class reverse_each_word {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String sentence=sc.nextLine();
        String_operations obj=new String_operations();
        obj.reverse(sentence);
    }
}
