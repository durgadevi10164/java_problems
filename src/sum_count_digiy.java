import java.util.Scanner;
public class sum_count_digiy {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the digit");
        int n=sc.nextInt();
        int sum=0;
        int count=0;
        while(n>0){
            int digit=n%10;
            sum=sum+digit;
            n=n/10;
            count=count+1;
        }
        System.out.println("sum"+sum);
        System.out.println("Count"+count);

    }
}
