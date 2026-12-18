package string;
import java.util.Scanner;
class reverse_order{
    void order(String str){
        String word="";
        String result="";
        for(int i=str.length()-1;i>=0;i--){
            char ch=str.charAt(i);
            if(ch!=' '){
                word=ch+word;
            }
            else{
                result=result+word+" ";
                word="";
            }
        }
        result=result+word;
        System.out.println("reverse order is:"+result);
    }
}

public class reverse_order_of_word {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String sentence=sc.nextLine();
        reverse_order obj=new reverse_order();
        obj.order(sentence);
    }
}
