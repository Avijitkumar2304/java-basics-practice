import java.util.Scanner;
public class revNumber {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your number ");
        int n;
        n=input.nextInt();
        int rev=0;
        int sum=0;
        int count=0;
        int product=1;
        while(n>0){
            product*=n%10;
            sum+=(n%10);
        rev=rev*10+(n%10);
        count++;
        n/=10;
        }
        System.out.println("The reverse of given number is "+ rev);
        System.out.println("The sum of given number is "+ sum);
        System.out.println("The product of given number is "+ product);
        System.out.println("The number of digits in number is "+ count);

    }
}
