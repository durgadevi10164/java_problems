package string;
import java.util.Scanner;

public class length_of_string {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the word");
        String name=sc.nextLine();
        int count=0;
        for(int i=0; ; i++){
            try{
                name.charAt(i);
                count++;
            }
            catch(StringIndexOutOfBoundsException e){
                break;
            }
        }
        System.out.println(count);
    }
}
