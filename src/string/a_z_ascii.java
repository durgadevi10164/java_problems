package string;
import java.util.Scanner;

public class a_z_ascii {
    public static void main(String[] args){
        for(char i='a';i<='z';i++){
            int ascii=(int) i;
            System.out.println(ascii);
        }
        System.out.println();
        for(char i='A';i<='Z';i++){
            int ascii=(int) i;
            System.out.println(ascii);
        }

    }
}
