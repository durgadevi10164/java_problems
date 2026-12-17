
public class one_N_using_recursion {
    public static void main(String[] args){
       Nprint(10);
    }
    public static void Nprint(int n){
        //base case
        if(n==1){
            System.out.println(1);
        }
        //recursive case
        else{
            System.out.println(n);
            Nprint(n-1);
        }
    }
}
