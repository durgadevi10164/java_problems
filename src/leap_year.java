import java.util.Scanner;
public class leap_year {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Year:");
        int year=sc.nextInt();
        String result=((year%400==0)||(year%4==0 && year%100!=0))?"leap year":"not a leap year";
        System.out.println(result);
    }
}
