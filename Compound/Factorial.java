import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your number");
        int num=input.nextInt();
        int fact=1;
        for(int i=1;i<=num;i++){
        fact*=i;
        }
        System.out.println("The factorial of "+ num +" is "+ fact);
    }
}
