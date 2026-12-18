package string;
import java.util.Scanner;
class Stringoperation{
    void replace(String str){
        String result="";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if (ch == ' ') {
                result=result+'-';

            }
            else{
                result=result+ch;
            }
        }
        System.out.println(result);
    }
}

public class replace_space_hyphens {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        Stringoperation obj=new Stringoperation();
        obj.replace(word);
    }
}
