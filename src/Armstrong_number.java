import java.util.Scanner;
public class Armstrong_number {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        int original=num1;
        int temp=num1;
        int count=0;
        int sum=0;
        while(temp>0){
            count=count+1;
            temp=temp/10;

        }
        temp=num1;
        while(temp>0){
            int digit=temp%10;
            sum=sum+(int)Math.pow(digit,count);
            temp=temp/10;

        }
        if(sum==original){
            System.out.println("Armstrong_number");
        }
        else{
            System.out.println("Not a Armstrong_number");
        }
    }
}
