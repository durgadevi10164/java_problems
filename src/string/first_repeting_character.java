package string;
import java.util.Scanner;
class first_repeating{
    void find_repeating(String str){
        boolean found=false;
        for(int i=0;i<str.length();i++){
            int count=0;
            for(int j=0;j<str.length();j++){
                if(str.charAt(i)==str.charAt(j)){
                    count++;
                }

            }
            if(count>=2){
                System.out.println("first _repaeting charcater:"+str.charAt(i));
                found=true;
                break;
            }

        }
        if(!found){
            System.out.println("no repeating character");
        }

    }
}




public class first_repeting_character {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        first_repeating obj=new first_repeating();
        obj.find_repeating(word);
    }
}
