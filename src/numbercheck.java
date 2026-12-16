import java.util.Scanner;
import java.util.Scanner;
public class numbercheck {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number :");
        int num=sc.nextInt();
        String result=(num>0)?"Positive":(num<0)?"Negative":"zero";
        System.out.println(result);
        sc.close();

    }
}
