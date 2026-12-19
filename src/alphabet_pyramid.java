import java.util.Scanner;
class pyramid{
    void alphabet(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                char ch=(char)('A'+j-1);
                System.out.print(ch+" ");
            }
            System.out.println();
        }

    }
}



public class alphabet_pyramid {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        pyramid obj=new pyramid();
        obj.alphabet(num);
    }
}
