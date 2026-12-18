package string;

import java.util.Scanner;

class String_operation{
    void find(String str){
        int count=0;
        String word="";
        String long_word="";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch!=' '){
                word=word+ch;
            }
            else{
                if(word.length()>long_word.length()){
                    long_word=word;
                }
                word="";
            }

        }
        if(word.length()>long_word.length()){
            long_word=word;
        }
        System.out.println(long_word);
    }
}

public class longest_word {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String sentence=sc.nextLine();
        String_operation obj=new String_operation();
        obj.find(sentence);
    }
}
