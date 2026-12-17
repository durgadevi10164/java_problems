package string;
import java.util.Scanner;

public class count_frequency {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        for(int i=0;i<word.length();i++){
            int count=0;
            boolean counted=false;
            for(int k=0;k<i;k++){
                if(word.charAt(i)==word.charAt(k)){
                    counted=true;
                    break;

                }
            }
            if (counted){
                continue;
            }
            for(int j=0;j<word.length();j++){
                if(word.charAt(i)==word.charAt(j)){
                    count++;
                }
            }
            System.out.println(word.charAt(i) + " = " + count);
        }

    }
}
