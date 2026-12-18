package string;
import java.util.Scanner;
class repeating{
    void find_repeating(String str){
        boolean found=false;
        for(int i=0;i<str.length();i++){
            int count=0;
            for(int j=0;j<str.length();j++){
                if(str.charAt(i)==str.charAt(j)){
                    count++;
                }

            }
            if(count==1){
                System.out.println("first non-repaeting charcater:"+str.charAt(i));
                found=true;
                break;
            }

        }
        if(!found){
            System.out.println("no non-repeating character");
        }

    }
}

public class first_nonrepeating_character {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        repeating obj=new repeating();
        obj.find_repeating(word);
    }
}
