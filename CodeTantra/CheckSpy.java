import java.util.Scanner;
public class CheckSpy {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your number ");
        int n;
        n=input.nextInt();
        
        int sum=0;
        int product=1;

        while(n>0){
            product*=n%10;
            sum+=(n%10);
        
        n/=10;
        }
        if(sum==product)
            System.out.println("The given number is spy number");
        else 
            System.out.println("The given number is not a spy number");
    }
}
