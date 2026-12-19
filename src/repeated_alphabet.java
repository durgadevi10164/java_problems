import java.util.Scanner;
class repeated{
    void repeat(int n){
        char ch='A';
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){

                System.out.print(ch+" ");

            }
            ch++;
            System.out.println();
        }
    }
}
public class repeated_alphabet {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        repeated obj=new repeated();
        obj.repeat(num);
    }
}
