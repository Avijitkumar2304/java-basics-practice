
import java.util.Scanner;
public class checkStrong {

    public static int fact(int n){
        int f=1;
        for(int i=1;i<=n;i++){
        f*=i;
    }
    return f;
}
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Enter your number");
        int n;
        
        n=input.nextInt();
        int sum=0;
        int original=n;
        while(n>0){
            sum+=fact(n%10);
            n/=10;
        }
        if(original==sum)
            System.out.println("Strong number");
        else
            System.out.println("Not a strong number");
    }
}
