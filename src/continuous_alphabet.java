import java.util.Scanner;
class alphabet{
    void continuous(int n){
        char ch='A';
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){

                System.out.print(ch+" ");
                ch++;
            }
            System.out.println();
        }
    }

}

public class continuous_alphabet {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        alphabet obj=new alphabet();
        obj.continuous(num);
    }
}
