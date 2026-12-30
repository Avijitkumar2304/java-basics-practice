
import java.util.Scanner;
public class PrimeinRange {
    public static boolean checkPrime(int n){
        int isPrime=1;
        if(n<=1)
        isPrime=0;
    else
        for(int j=2;j*j<=n;j++){
         if(n%j==0){
            isPrime=0;
            break;
         }
        }
        if(isPrime==1)
            return true;
        else
            return false;
    }

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter N");
        int n;
        n=input.nextInt();
        int m;
        m=input.nextInt();
        for(int i=n;i<=m;i++){
            if(checkPrime(i))
        System.out.println(i);
        }
    }
}
