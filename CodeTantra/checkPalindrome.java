import java.util.Scanner;
public class checkPalindrome {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your number ");
        int n;
        n=input.nextInt();
        int rev=0;
        int original=n;
        
        while(n>0){
        rev=rev*10+(n%10);
        n/=10;
    }
    if(original==rev)
        System.out.println("PALINDROME");
    else
        System.out.println("NOT PALINDROME");
    }
}
