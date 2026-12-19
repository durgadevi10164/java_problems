import java.util.Scanner;
class alphabetic_pattern{
    void alphabet(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                char ch=(char)('A'+j-1);
                System.out.print(ch+" ");

            }
            System.out.println();
        }

    }
}


public class alphabet_pattern {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        alphabetic_pattern obj =new alphabetic_pattern();
        obj.alphabet(num);
    }
}
