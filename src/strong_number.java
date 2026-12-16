import java.util.Scanner;
public class strong_number {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int original=num;

        int sum=0;
        while(num>0){
            int fact=1;
            int digit=num%10;
            for(int i=1;i<=digit;i++){
                fact=fact*i;
            }
            sum=sum+fact;
            num=num/10;
        }
        if (original==sum){
            System.out.println("strong number");
        }
        else{
            System.out.println("not a Strong number");
        }
    }
}
