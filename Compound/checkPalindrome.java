import java.util.Scanner;
public class checkPalindrome {
    public static void main(String[] args) {
        System.out.println("Enter your number");
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        if(checkNum(num))
            System.out.println("The given number is Palindrome");
        else
            System.out.println("The given number is not Palindrome");
    }
    public static boolean checkNum(int num){
        int a=num;
        int rev=0;
        while(num>0){
            rev=rev*10+num%10;
            num/=10;
        }
        if(rev==a)
            return true;

        return false;
    }
}
