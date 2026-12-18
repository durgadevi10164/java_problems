package string;
import java.util.Scanner;

public class Anagram {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String  s1=sc.nextLine();
        String s2=sc.nextLine();
        s1=s1.toLowerCase();
        s2=s2.toLowerCase();
        if(s1.length()!=s2.length()) {
            System.out.println("Not an anagram");
            return;
        }
        int count=0;
        for(int i=0;i<s1.length();i++){
            int freq1=0;
            int freq2=0;
            for(int j=0;j<s1.length();j++){
                if(s1.charAt(i)==s1.charAt(j)){
                    freq1++;
                }
            }
            for(int k=0;k<s2.length();k++){
                if(s1.charAt(i)==s2.charAt(k)){
                    freq2++;
                }
            }
            if(freq1==freq2){
                count++;
            }


        }
        if(count==s1.length()){
            System.out.println("Anagram");
        }
        else{
            System.out.println("not an angram");
        }
    }
}
