
import java.util.Scanner;
public class CheckEvenOdd {
public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    System.out.println("Enter your number ");
    int n;
    n=input.nextInt();
    int m=1;
    //if last bit is 0 means even else odd
    if((n & 1) == 1)
        System.out.println("Odd");
    else 
        System.out.println("Even");
}
    
}
