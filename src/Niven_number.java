import java.util.Scanner;
public class Niven_number {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int original=num;
        int sum=0;
        while(num>0){
            int digit=num%10;
            sum=sum+digit;
            num=num/10;
        }
        if(original%sum==0){
            System.out.println("Niven number");
        }
        else{
            System.out.println("Not a niven number");
        }
    }
}
