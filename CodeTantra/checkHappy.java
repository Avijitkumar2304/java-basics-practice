import java.util.Scanner;
public class checkHappy {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your number");
        int n=input.nextInt();
        int temp=n;
       
        while(n>=10){
        int sum=0;
        while(n>0){
         
        sum+=(n%10)*(n%10);
        n/=10;
            }
            n=sum;
        }
        if(n==1||n==7)
            System.out.println("Happy number");
        else
            System.out.println("Unhappy number");
    }
}

