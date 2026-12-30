
import java.util.Scanner;
public class CheckPrime{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter N");
        int n;
        n=input.nextInt();
        int isPrime=1;
        if(n<=1)
        isPrime=0;
    else
        for(int i=2;i*i<=n;i++){
         if(n%i==0)
            isPrime=0;
            break;
        }
        if(isPrime==1)
            System.out.println("Given number is prime");
        else
            System.out.println("Given number is not Prime ");
    }
}
