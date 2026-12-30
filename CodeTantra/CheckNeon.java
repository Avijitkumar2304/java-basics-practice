import java.util.Scanner;
public class CheckNeon {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your number");
        int n=input.nextInt();
        int square=n*n;
        int sum=0;
        while(square>0){
            sum+=square%10;
            square/=10;
        }
        if(sum==n)
            System.out.println("Neon number");
        else
            System.out.println("Not a neon number");
    }
}
